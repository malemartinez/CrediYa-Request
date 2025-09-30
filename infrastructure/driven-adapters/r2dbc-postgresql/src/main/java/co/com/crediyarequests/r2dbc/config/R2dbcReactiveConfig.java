package co.com.crediyarequests.r2dbc.config;


import co.com.crediyarequests.model.loanrequest.gateways.LoanRequestPort;
import co.com.crediyarequests.r2dbc.helper.TransactionalLoanRequestAdapter;
import co.com.crediyarequests.usecase.loanrequest.LoanRequestUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;

@Configuration
public class R2dbcReactiveConfig {
    @Bean
    public TransactionalOperator transactionalOperator(R2dbcTransactionManager transactionManager) {
        return TransactionalOperator.create(transactionManager);
    }

    @Bean
    @Primary
    public LoanRequestPort loanrequestPort(LoanRequestUseCase loanRequestUseCase,
                                        TransactionalOperator transactionalOperator) {

         return new TransactionalLoanRequestAdapter(transactionalOperator, loanRequestUseCase);
    }
}
