package co.com.crediyarequests.r2dbc.helper;

import co.com.crediyarequests.model.loanrequest.LoanRequest;
import co.com.crediyarequests.model.loanrequest.gateways.LoanRequestPort;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class TransactionalLoanRequestAdapter implements LoanRequestPort {

    private final TransactionalOperator operator;
    private final LoanRequestPort delegate;

    @Override
    public Mono<LoanRequest> create(LoanRequest loanRequest) {
        return delegate.create(loanRequest)
                .as(operator::transactional);
    }
}
