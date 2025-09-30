package co.com.crediyarequests.api.mapper;

import co.com.crediyarequests.api.auth.LogInDTO;
import co.com.crediyarequests.api.auth.TokenResponse;
import co.com.crediyarequests.model.auth.LogIn;
import co.com.crediyarequests.model.auth.Token;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    AuthMapper INSTANCE = Mappers.getMapper(AuthMapper.class);

    LogIn toDomain(LogInDTO dto);

    TokenResponse toResponse(Token token);
}
