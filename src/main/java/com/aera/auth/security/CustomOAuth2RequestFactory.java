package com.aera.auth.security;

public class CustomOAuth2RequestFactory {

    private final CustomClientDetailsService clientDetailsService;

    public CustomOAuth2RequestFactory(CustomClientDetailsService clientDetailsService) {
        this.clientDetailsService = clientDetailsService;
    }
}
