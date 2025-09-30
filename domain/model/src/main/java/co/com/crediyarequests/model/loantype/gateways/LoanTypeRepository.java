package co.com.crediyarequests.model.loantype.gateways;

import co.com.crediyarequests.model.loantype.LoanType;
import reactor.core.publisher.Mono;

public interface LoanTypeRepository {
    Mono<LoanType> findById(Long id);
}
