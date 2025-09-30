package co.com.crediyarequests.api.security;

import co.com.crediyarequests.model.auth.gateways.AuthenticatedUserProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SpringSecurityUserProvider implements AuthenticatedUserProvider {


    @Override
    public Mono<String> getUsername() {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName());
    }

    @Override
    public Mono<List<String>> getRoles() {
        return ReactiveSecurityContextHolder.getContext()
                .map(SecurityContext::getAuthentication)
                .map(Authentication::getAuthorities)
                .map(auths -> auths.stream()
                        .map(Object::toString)
                        .collect(Collectors.toList()));
    }

    @Override
    public Mono<String> getCredencials(){
       return  ReactiveSecurityContextHolder.getContext()
                .map(SecurityContext::getAuthentication)
                .map(authentication -> authentication.getCredentials().toString());
    }
 }
