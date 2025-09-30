package co.com.crediyarequests.model.loantype;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanType {
    private Long id;
    private String name;
    private Integer minimumAmount;
    private Integer maximumAmount;
    private Double interestRate;
    private Boolean automaticValidation;
}
