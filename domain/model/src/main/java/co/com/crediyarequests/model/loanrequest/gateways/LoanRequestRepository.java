package co.com.crediyarequests.model.loanrequest.gateways;

import co.com.crediyarequests.model.loanrequest.LoanRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface LoanRequestRepository {
    Mono<LoanRequest> save(LoanRequest loanRequest);
    Flux<LoanRequest> findByUserDocument(String document);
}
