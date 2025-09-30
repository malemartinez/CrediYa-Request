package co.com.crediyarequests.usecase.auth;

import co.com.crediyarequests.model.auth.LogIn;
import co.com.crediyarequests.model.auth.Token;
import co.com.crediyarequests.model.auth.gateways.AuthRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class AuthUseCase {

    private final AuthRepository authRepository;


    public Mono<Token> logIn(LogIn dto) {
        return authRepository.logIn(dto);
    }
}
