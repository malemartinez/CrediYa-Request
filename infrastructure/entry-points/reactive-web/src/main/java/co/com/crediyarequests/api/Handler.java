package co.com.crediyarequests.api;

import co.com.crediyarequests.api.dto.LoanRequestDTO;
import co.com.crediyarequests.api.mapper.LoanRequestMapper;
import co.com.crediyarequests.model.loanrequest.LoanRequest;
import co.com.crediyarequests.model.loanrequest.gateways.LoanRequestPort;
import co.com.crediyarequests.usecase.loanrequest.LoanRequestUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class Handler {
    private  final LoanRequestPort useCase;
    private  final LoanRequestMapper loanMapper;

    public Mono<ServerResponse> POSTSaveLoanRequest(ServerRequest serverRequest) {

        return serverRequest.bodyToMono(LoanRequestDTO.class)
                .doOnNext(u -> log.info("[LoanRequestHandler] Recibida solicitud de préstamo, LoanRequest={}", u))
                .map(loanMapper::toDomain)
                .flatMap(useCase::create)
                .map(loanMapper::toResponse)
                .flatMap(loan -> ServerResponse.ok().bodyValue(loan));

    }
}
