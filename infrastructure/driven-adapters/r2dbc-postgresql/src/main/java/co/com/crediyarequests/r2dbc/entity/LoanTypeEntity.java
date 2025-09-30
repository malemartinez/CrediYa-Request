package co.com.crediyarequests.r2dbc.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("loan_types")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class LoanTypeEntity {

    @Id
    @Column("id_loan_type")
    private Long id;
    private String name;
    private String description;
    private Integer minimumAmount;
    private Integer maximumAmount;
    private Double interestRate;
    private Boolean automaticValidation;

}
