package org.pavan.ecommercewebsite.authorizationServer.providers;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

public class PasswordGrantAuthenticationProvider implements AuthenticationProvider {
    private final AuthenticationManager authenticationManager;

    public PasswordGrantAuthenticationProvider(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @Override
    public Authentication authenticate(Authentication authentication) {
        PasswordGrantAuthenticationToken authToken = (PasswordGrantAuthenticationToken) authentication;

        // This line calls DaoAuthenticationProvider internally
        Authentication userAuth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authToken.getPrincipal(), authToken.getCredentials()
                )
        );

        // After successful user authentication → generate tokens here
        return userAuth; // Later wrap this into OAuth2 token response
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return PasswordGrantAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
