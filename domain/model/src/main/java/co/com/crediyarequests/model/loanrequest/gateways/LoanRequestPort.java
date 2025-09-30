package co.com.crediyarequests.model.loanrequest.gateways;

import co.com.crediyarequests.model.loanrequest.LoanRequest;
import reactor.core.publisher.Mono;

public interface LoanRequestPort {
    Mono<LoanRequest> create(LoanRequest loanRequest);
}
