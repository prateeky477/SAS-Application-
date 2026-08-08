package com.pratk.SaS.config;

import com.pratk.SaS.security.CustomUserDetails;
import com.pratk.SaS.security.CustomUserDetailsDeserializer;
import com.pratk.SaS.security.CustomUserDetailsSerializer;
import com.pratk.SaS.security.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.jackson.SecurityJacksonModules;
import org.springframework.security.oauth2.server.authorization.jackson.OAuth2AuthorizationServerJacksonModule;
import tools.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;

@Configuration
public class AuthorizationServerJacksonConfig {

    @Bean("authorizationServerObjectMapper")
    public JsonMapper authorizationServerObjectMapper(CustomUserDetailsService userDetailsService) {
        ClassLoader loader = getClass().getClassLoader();

        BasicPolymorphicTypeValidator.Builder builder =
                BasicPolymorphicTypeValidator.builder()
                        .allowIfSubType(CustomUserDetails.class);

        SimpleModule customUserDetailsModule = new SimpleModule("CustomUserDetailsModule");
        customUserDetailsModule.addSerializer(CustomUserDetails.class, new CustomUserDetailsSerializer());
        customUserDetailsModule.addDeserializer(CustomUserDetails.class, new CustomUserDetailsDeserializer(userDetailsService));

        return JsonMapper.builder()
                .addModules(SecurityJacksonModules.getModules(loader, builder))
                .addModule(new OAuth2AuthorizationServerJacksonModule())
                .addModule(customUserDetailsModule)
                .build();
    }
}