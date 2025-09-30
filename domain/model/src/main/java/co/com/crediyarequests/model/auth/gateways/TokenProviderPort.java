package co.com.crediyarequests.model.auth.gateways;

import java.util.List;
import java.util.Map;

public interface TokenProviderPort {
    boolean validateToken(String token);
    String extractSubject(String token);
    List<String> extractRoles(String token);
}
