package co.com.crediyarequests.r2dbc;

import co.com.crediyarequests.model.exceptions.BusinessException;
import co.com.crediyarequests.model.loanrequest.LoanRequest;
import co.com.crediyarequests.model.loanrequest.gateways.LoanRequestRepository;
import co.com.crediyarequests.model.loanstatus.LoanStatus;
import co.com.crediyarequests.model.loantype.LoanType;
import co.com.crediyarequests.r2dbc.entity.LoanRequestEntity;
import co.com.crediyarequests.r2dbc.entity.LoanRequestWithType;
import co.com.crediyarequests.r2dbc.helper.ReactiveAdapterOperations;
import lombok.extern.slf4j.Slf4j;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Repository
public class LoanRequestRepositoryAdapter extends ReactiveAdapterOperations<
    LoanRequest,
        LoanRequestEntity,
    Long,
        LoanRequestReactiveRepository
> implements LoanRequestRepository {
    public LoanRequestRepositoryAdapter(LoanRequestReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, LoanRequest.class));
    }

    @Override
    public Mono<LoanRequest> save(LoanRequest loanRequest){
        log.debug("[LoanRequestRepositoryAdapter] Preparando entidad para persistencia, userDocument={}, loanType={}",
                loanRequest.getUserDocument(),
                loanRequest.getType());

        LoanRequestEntity entity = LoanRequestEntity.builder()
                .userDocument(loanRequest.getUserDocument())
                .email(loanRequest.getEmail())
                .amount(loanRequest.getAmount())
                .term(loanRequest.getTerm())
                .loanTypeId(loanRequest.getType().getId())
                .loanStatusId(loanRequest.getStatus())
                .build();

        return repository.save(entity)
                .map(this::toDomain)
                .doOnSuccess(u -> log.trace("[LoanRequestRepositoryAdapter] Solicitud guardada con id={} para userDocument={}",
                                u.getId(), loanRequest.getUserDocument()))
                .doOnError(e -> log.error("[LoanRequestRepositoryAdapter] Error al guardar solicitud: {}", e.getMessage(), e))
                .onErrorMap(org.springframework.dao.DataIntegrityViolationException.class,
                        ex ->  {
                            log.warn("Violación de integridad al guardar solicitud [{}]: {}", loanRequest, ex.getMessage());
                            return new BusinessException("Violación de datos para guardado de la solicitud");
                        });
    }

    @Override
    public Flux<LoanRequest> findByUserDocument(String document) {
        return null;
    }

    public Mono<LoanRequest> findById(Long id) {
        return repository.findLoanRequestWithTypeById(id)
                .map(this::toDomain);
    }


    private LoanRequest toDomain(LoanRequestEntity entity) {
        return LoanRequest.builder()
                .id(entity.getId().toString())
                .userDocument(entity.getUserDocument())
                .email(entity.getEmail())
                .amount(entity.getAmount())
                .term(entity.getTerm())
                .type(LoanType.builder()
                        .id(entity.getLoanTypeId())
                        .build())
                .status(LoanStatus.valueOf(entity.getLoanStatusId().name()))
                .build();
    }

    private LoanRequest toDomain(LoanRequestWithType row) {
        return LoanRequest.builder()
                .id(row.getLoanRequestId().toString())
                .userDocument(row.getUserDocument())
                .email(row.getEmail())
                .amount(row.getAmount())
                .term(row.getTerm())
                .status(LoanStatus.valueOf(row.getLoanStatus()))
                .type(LoanType.builder()
                        .id(row.getLoanTypeId())
                        .name(row.getLoanTypeName())
                        .minimumAmount(row.getMinimumAmount())
                        .maximumAmount(row.getMaximumAmount())
                        .interestRate(row.getInterestRate())
                        .automaticValidation(row.getAutomaticValidation())
                        .build())
                .build();
    }
}
