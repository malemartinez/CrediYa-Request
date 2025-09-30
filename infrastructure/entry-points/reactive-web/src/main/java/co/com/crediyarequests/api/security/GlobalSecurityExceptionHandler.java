package co.com.crediyarequests.api.security;

import co.com.crediyarequests.api.error.ErrorResponseUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.server.ServerAuthenticationEntryPoint;
import org.springframework.security.web.server.authorization.ServerAccessDeniedHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
@Slf4j
@Component
public class GlobalSecurityExceptionHandler
        implements ServerAccessDeniedHandler, ServerAuthenticationEntryPoint {

    @Override
    public Mono<Void> commence(ServerWebExchange exchange, AuthenticationException ex) {

        log.error("Error: Token inválido o ausente  {}", exchange.getRequest().getPath().value());
        return ErrorResponseUtil.writeError(
                exchange,
                HttpStatus.UNAUTHORIZED,
                "Token inválido o ausente"
        );
    }

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, AccessDeniedException denied) {
        log.error("Error: No tiene permisos suficientes {}", exchange.getRequest().getPath().value());
        return ErrorResponseUtil.writeError(
                exchange,
                HttpStatus.FORBIDDEN,
                "No tienes permisos suficientes"
        );
    }
}

