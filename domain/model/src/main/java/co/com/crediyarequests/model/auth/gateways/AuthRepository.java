package co.com.crediyarequests.model.auth.gateways;

import co.com.crediyarequests.model.auth.LogIn;
import co.com.crediyarequests.model.auth.Token;
import reactor.core.publisher.Mono;

public interface AuthRepository {
    Mono<Token> logIn(LogIn logIn);
}
