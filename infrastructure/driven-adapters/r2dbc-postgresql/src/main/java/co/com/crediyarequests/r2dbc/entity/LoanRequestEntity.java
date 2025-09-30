package co.com.crediyarequests.r2dbc.entity;

import co.com.crediyarequests.model.loanstatus.LoanStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("loan_requests")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class LoanRequestEntity {

    @Id
    @Column("id_loan_request")
    private Long id;

    private String userDocument;
    private String email;

    private Double amount;
    private Integer term;

    @Column("id_loan_type")
    private Long loanTypeId;

    @Column("loan_status")
    private LoanStatus loanStatusId;

}