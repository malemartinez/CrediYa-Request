package co.com.crediyarequests.r2dbc;

import co.com.crediyarequests.r2dbc.entity.LoanRequestEntity;
import co.com.crediyarequests.r2dbc.entity.LoanRequestWithType;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;


public interface LoanRequestReactiveRepository extends ReactiveCrudRepository<LoanRequestEntity, Long>, ReactiveQueryByExampleExecutor<LoanRequestEntity> {

    @Query("""
           SELECT lr.id_loan_request     AS loanRequestId,
                  lr.user_document       AS userDocument,
                  lr.email               AS email,
                  lr.amount              AS amount,
                  lr.term                AS term,
                  lr.loan_status         AS loanStatus,
                  lt.id_loan_type        AS loanTypeId,
                  lt.name                AS loanTypeName,
                  lt.description         AS loanTypeDescription,
                  lt.minimum_amount      AS minimumAmount,
                  lt.maximum_amount      AS maximumAmount,
                  lt.interest_rate       AS interestRate,
                  lt.automatic_validation AS automaticValidation
           FROM loan_requests lr
           JOIN loan_types lt ON lr.id_loan_type = lt.id_loan_type
           WHERE lr.id_loan_request = :id""")
    Mono<LoanRequestWithType> findLoanRequestWithTypeById(Long id);
}
