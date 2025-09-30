package co.com.crediyarequests.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanRequestWithType {
    private Long loanRequestId;
    private String userDocument;
    private String email;
    private Double amount;
    private Integer term;
    private String loanStatus;

    private Long loanTypeId;
    private String loanTypeName;
    private String loanTypeDescription;
    private Integer minimumAmount;
    private Integer maximumAmount;
    private Double interestRate;
    private Boolean automaticValidation;
}
