package co.com.crediyarequests.usecase.loanrequest;

import co.com.crediyarequests.model.LoggerPort;
import co.com.crediyarequests.model.Validator;
import co.com.crediyarequests.model.auth.gateways.AuthenticatedUserProvider;
import co.com.crediyarequests.model.exceptions.BusinessException;
import co.com.crediyarequests.model.exceptions.ValidationException;
import co.com.crediyarequests.model.loanrequest.LoanRequest;
import co.com.crediyarequests.model.loanrequest.gateways.LoanRequestPort;
import co.com.crediyarequests.model.loanrequest.gateways.LoanRequestRepository;
import co.com.crediyarequests.model.loanstatus.LoanStatus;
import co.com.crediyarequests.model.loantype.gateways.LoanTypeRepository;
import co.com.crediyarequests.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.List;


@RequiredArgsConstructor
public class LoanRequestUseCase implements LoanRequestPort {

    private final LoanRequestRepository repository;
    private final LoanTypeRepository loanTypeRepository;
    private final UserRepository userClient;
    private final LoggerPort logger;
    private final AuthenticatedUserProvider authenticatedUserProvider;

    @Override
    public Mono<LoanRequest> create(LoanRequest loanRequest){

        logger.debug("[LoanRequestUseCase] Iniciando creación de solicitud para documento= {}" , loanRequest.getUserDocument());

        return Mono.justOrEmpty(loanRequest)
                .switchIfEmpty(Mono.error(new ValidationException(List.of("La solicitud no puede ser nula"))))
                .map(req -> {
                    Validator.of(req)
                            .validate(r -> r.getUserDocument() != null && !r.getUserDocument().isBlank(),
                                    "El documento del usuario es obligatorio")
                            .validate(r -> r.getEmail() != null && !r.getEmail().isBlank(),
                                    "El email es obligatorio")
                            .validate(r -> r.getAmount() != null && r.getAmount() > 0,
                                    "El monto debe ser mayor a 0")
                            .validate(r -> r.getTerm() != null && r.getTerm() > 0,
                                    "El plazo debe ser mayor a 0")
                            .validate(r -> r.getType() != null,
                                    "El tipo de préstamo es obligatorio")
                            .throwIfInvalid();

                    return req;
                })
                .flatMap(req -> authenticatedUserProvider.getUsername()
                        .filter(userName -> userName.equals(req.getEmail()))
                        .switchIfEmpty(Mono.error(new BusinessException("Solo puedes crear solicitudes para tu propio usuario")))
                        .doOnNext(u -> logger.debug("[LoanRequestUseCase] Solo se puede crear solicitudes para el mismo usuario: {}", u))
                        .thenReturn(req)
                )
                .flatMap(req -> authenticatedUserProvider.getCredencials()
                        .flatMap(token -> userClient.getUserByDocument(req.getUserDocument(), token)
                                .switchIfEmpty(Mono.error(new BusinessException("Usuario no existe")))
                                .doOnNext(u -> logger.debug("[LoanRequestUseCase] Usuario válido: {}", u.getDocumentIdentification()))
                                .thenReturn(req) // seguimos con la request original
                        )
                )
                .flatMap(req -> loanTypeRepository.findById(req.getType().getId())
                        .switchIfEmpty(Mono.error(new BusinessException("El tipo de préstamo no existe")))
                        .doOnNext(type -> logger.debug("[LoanRequestUseCase] Tipo de préstamo válido: {}", type.getId()))
                        .thenReturn(req)
                )
                .flatMap(req -> {
                    req.setStatus(LoanStatus.PENDIENTE_REVISION);
                    logger.info("[LoanRequestUseCase] Validaciones completadas, guardando solicitud para userDocument={}", loanRequest.getUserDocument());
                    return repository.save(req);
                });
    }

}
