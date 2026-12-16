package com.example.clashroyaledraft.feign;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/** Adds the Clash Royale API bearer token to every outgoing Feign request. */
@Component
public class ClashApiAuthInterceptor implements RequestInterceptor {

    private final String token;

    public ClashApiAuthInterceptor(@Value("${clash-token:}") String token) {
        this.token = token;
    }

    @Override
    public void apply(RequestTemplate template) {
        template.header("Accept", "application/json");
        template.header("Authorization", "Bearer " + token);
    }
}
