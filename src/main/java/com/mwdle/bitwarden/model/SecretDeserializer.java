package com.mwdle.bitwarden.model;

import edu.umd.cs.findbugs.annotations.NonNull;
import hudson.util.Secret;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.std.StdDeserializer;

/**
 * Deserializes JSON string values directly into Jenkins {@link Secret} instances.
 */
public final class SecretDeserializer extends StdDeserializer<Secret> {

    public SecretDeserializer() {
        super(Secret.class);
    }

    @Override
    @NonNull
    public Secret deserialize(@NonNull JsonParser p, @NonNull DeserializationContext ctxt) throws JacksonException {
        return Secret.fromString(_parseString(p, ctxt, this));
    }
}
