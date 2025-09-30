package co.com.crediyarequests.model.user.gateways;

import co.com.crediyarequests.model.user.User;
import reactor.core.publisher.Mono;

public interface UserRepository {
    Mono<User> getUserByDocument(String documentNumber , String token);
}
