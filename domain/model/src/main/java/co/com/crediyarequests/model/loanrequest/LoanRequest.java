package co.com.crediyarequests.model.loanrequest;
import co.com.crediyarequests.model.loanstatus.LoanStatus;
import co.com.crediyarequests.model.loantype.LoanType;
import lombok.*;
import lombok.NoArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanRequest {
    private String id;
    private String userDocument;
    private String email;
    private Double amount;
    private Integer term;
    private LoanType type;
    private LoanStatus status;
}


