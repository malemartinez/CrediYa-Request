package co.com.crediyarequests.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Solicitud de préstamo")
public record LoanRequestDTO(

        @Schema(description = "Documento del usuario", example = "C123456456")
        String userDocument,

        @Schema(description = "Email del usuario", example = "Alejandra@mail.com")
        String email,

        @Schema(description = "Monto préstamo", example = "500000")
        Double amount,

        @Schema(description = "Tiempo del préstamo en meses", example = "24")
        Integer term,

        @Schema(description = "Tipo de préstamo", example = "1")
        String type
)
{}
