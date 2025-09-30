package co.com.crediyarequests.consumer.config;

import co.com.crediyarequests.model.exceptions.BusinessException;
import co.com.crediyarequests.model.exceptions.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import reactor.core.publisher.Mono;

@Slf4j
public class WebClientErrorHandler {

    public static ExchangeFilterFunction errorHandlingFilter() {
        return ExchangeFilterFunction.ofResponseProcessor(WebClientErrorHandler::handleResponse);
    }

    private static Mono<ClientResponse> handleResponse(ClientResponse response) {
        if (response.statusCode().is4xxClientError()) {
            return response.bodyToMono(String.class)
                    .defaultIfEmpty("Error 4xx en la petición")
                    .flatMap(body -> {
                        log.warn("[WebClientErrorHandler] Error 4xx: status={}, body={}", response.statusCode(), body);
                        if (response.statusCode() == HttpStatus.NOT_FOUND) {
                            return Mono.error(new BusinessException("Recurso no encontrado"));
                        } else if (response.statusCode() == HttpStatus.UNAUTHORIZED) {
                            return Mono.error(new BusinessException("Token inválido o expirado"));
                        }
                        return Mono.error(new ValidationException(
                                java.util.List.of("Error en la petición: " + body))
                        );
                    });
        } else if (response.statusCode().is5xxServerError()) {
            return response.bodyToMono(String.class)
                    .defaultIfEmpty("Error 5xx en el servidor")
                    .flatMap(body -> {
                        log.error("[WebClientErrorHandler] Error 5xx: status={}, body={}", response.statusCode(), body);
                        return Mono.error(new RuntimeException("Error en servidor remoto: " + body));
                    });
        }
        return Mono.just(response);
    }
}

