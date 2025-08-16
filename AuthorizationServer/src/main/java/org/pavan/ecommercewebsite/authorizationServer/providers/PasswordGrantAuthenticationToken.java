package org.pavan.ecommercewebsite.authorizationServer.providers;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class PasswordGrantAuthenticationToken extends AbstractAuthenticationToken {

    private final Authentication clientPrincipal;
    private final String username;
    private final String password;
    private final String scope;

    public PasswordGrantAuthenticationToken(Authentication clientPrincipal, String username, String password, String scope) {
        super(null);
        this.clientPrincipal = clientPrincipal;
        this.username = username;
        this.password = password;
        this.scope = scope;
        setAuthenticated(false);
    }

    @Override
    public Object getCredentials() {
        return this.password;
    }

    @Override
    public Object getPrincipal() {
        return this.username;
    }

    public Authentication getClientPrincipal() {
        return clientPrincipal;
    }

    public String getScope() {
        return scope;
    }
}
