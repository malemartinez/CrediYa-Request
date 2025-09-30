package co.com.crediyarequests.model.auth.gateways;

import reactor.core.publisher.Mono;

import java.util.List;

public interface AuthenticatedUserProvider {
    Mono<String> getUsername();
    Mono<List<String>> getRoles();
    Mono<String> getCredencials();
}
