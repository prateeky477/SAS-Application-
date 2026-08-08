// CustomUserDetailsSerializer.java
package com.pratk.SaS.security;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;

public class CustomUserDetailsSerializer extends StdSerializer<CustomUserDetails> {

    public CustomUserDetailsSerializer() { super(CustomUserDetails.class); }

    @Override
    public void serialize(CustomUserDetails value, JsonGenerator gen, SerializationContext ctxt) {
        gen.writeStartObject();
        gen.writeStringProperty("username", value.getUsername());
        gen.writeEndObject();
    }
}