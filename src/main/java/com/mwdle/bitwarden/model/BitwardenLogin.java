package com.mwdle.bitwarden.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import hudson.util.Secret;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * The login credentials (username and password) of a Bitwarden item.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record BitwardenLogin(
        @CheckForNull @JsonDeserialize(using = SecretDeserializer.class)
        Secret username,

        @CheckForNull @JsonDeserialize(using = SecretDeserializer.class)
        Secret password) {}
