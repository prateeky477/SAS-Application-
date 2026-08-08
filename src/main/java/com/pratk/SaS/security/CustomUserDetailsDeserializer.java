// CustomUserDetailsDeserializer.java
package com.pratk.SaS.security;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.std.StdDeserializer;
import tools.jackson.databind.JsonNode;

public class CustomUserDetailsDeserializer extends StdDeserializer<CustomUserDetails> {

    private final CustomUserDetailsService userDetailsService;

    public CustomUserDetailsDeserializer(CustomUserDetailsService userDetailsService) {
        super(CustomUserDetails.class);
        this.userDetailsService = userDetailsService;
    }

    @Override
    public CustomUserDetails deserialize(JsonParser p, DeserializationContext ctxt) {
        JsonNode node = ctxt.readTree(p);
        String username = node.get("username").asString();
        return (CustomUserDetails) userDetailsService.loadUserByUsername(username);
    }
}