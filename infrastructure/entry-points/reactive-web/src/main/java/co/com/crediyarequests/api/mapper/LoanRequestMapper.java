package co.com.crediyarequests.api.mapper;

import co.com.crediyarequests.api.dto.LoanRequestDTO;
import co.com.crediyarequests.api.dto.ResposeLoanRequestDTO;
import co.com.crediyarequests.model.loanrequest.LoanRequest;
import co.com.crediyarequests.model.loantype.LoanType;
import lombok.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface LoanRequestMapper {

    LoanRequestMapper INSTANCE = Mappers.getMapper(LoanRequestMapper.class);

    @Mapping(source = "type", target = "type", qualifiedByName = "mapStringToLoanType")
    LoanRequest toDomain(LoanRequestDTO dto);

    @Mapping(source = "type", target = "type", qualifiedByName = "mapLoanTypeToString")
    ResposeLoanRequestDTO toResponse(LoanRequest loanRequest);


    @Named("mapStringToLoanType")
    default LoanType mapStringToLoanType(String loanType) {
        if (loanType == null) return null;
        return LoanType.builder()
                .id(Long.valueOf(loanType))
                .build();
    }

    @Named("mapLoanTypeToString")
    default String mapLoanTypeToString(LoanType loanType) {
        return loanType != null ? loanType.getId().toString() : null;
    }
}
