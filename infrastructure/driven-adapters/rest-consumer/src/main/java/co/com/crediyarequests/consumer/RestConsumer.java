package co.com.crediyarequests.consumer;

import co.com.crediyarequests.model.auth.LogIn;
import co.com.crediyarequests.model.auth.Token;
import co.com.crediyarequests.model.auth.gateways.AuthRepository;
import co.com.crediyarequests.model.user.User;
import co.com.crediyarequests.model.user.gateways.UserRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class RestConsumer implements UserRepository , AuthRepository {
    private final WebClient client;

    @Override
    @CircuitBreaker(name = "getUserByDocument", fallbackMethod = "getUserByDocumentFallback")
    public Mono<User> getUserByDocument(String documentNumber , String token) {

        log.debug("[RestConsumerGetUserByDocument] Iniciando consulta de usuario con documentNumber: {}" , documentNumber);

        return client
                .get()
                .uri("/api/v1/usuario/{documentNumber}", documentNumber)
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .bodyToMono(User.class)
                .doOnNext(user -> log.info("[RestConsumerGetUserByDocument] Usuario obtenido correctamente: {} " , user.getDocumentIdentification()))
                .doOnError(error -> log.error("[RestConsumerGetUserByDocument] Error al consultar usuario con documentNumber= {}" , documentNumber, error))
                .doOnTerminate(() -> log.debug("[RestConsumerGetUserByDocument] Finalizó flujo de consulta para documentNumber= {}" , documentNumber));
    }

    public Mono<User> getUserByDocumentFallback(String documentNumber, Throwable ex) {
        log.error("[RestConsumerGetUserByDocument] Fallo al consultar el usuario con documento : {}", documentNumber);
        return Mono.error(new RuntimeException("Fallo al consultar el usuario con documento " + documentNumber, ex));
    }

    @Override
    @CircuitBreaker(name = "logIn", fallbackMethod = "logInFallback")
    public Mono<Token> logIn(LogIn logIn) {

        log.debug("[RestConsumerLogIn] Iniciando sesion para cliente: {}" , logIn.getEmail());

        return client
                .post()
                .uri("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(logIn)
                .retrieve()
                .bodyToMono(Token.class)
                .doOnNext(token -> log.info("[RestConsumerLogIn] Usuario logueado correctamente: {} " , logIn.getEmail()))
                .doOnError(error -> log.error("[RestConsumerLogIn] Error al intentar iniciar sesión = {}" , logIn.getEmail(), error))
                .doOnTerminate(() -> log.debug("[RestConsumerLogIn] Finalizó flujo de inicio de sesión para = {}" , logIn.getEmail()));

    }

    public Mono<User> logInFallback(LogIn logIn, Throwable ex) {
        log.error("[RestConsumerLogIn] Fallo al iniciar sesion para : {}", logIn.getEmail());
        return Mono.error(new RuntimeException("Fallo al iniciar sesion para : " + logIn.getEmail(), ex));
    }
}
