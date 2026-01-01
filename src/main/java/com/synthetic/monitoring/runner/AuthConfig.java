package com.synthetic.monitoring.runner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.synthetic.monitoring.model.enums.AuthType;
import org.springframework.http.HttpHeaders;

import java.util.Map;

public class AuthConfig {

    private final AuthType type;
    private final Map<String, String> config;

    private AuthConfig(AuthType type, Map<String, String> config) {
        this.type = type;
        this.config = config;
    }

    public AuthType getType() {
        return type;
    }

    public Map<String, String> getConfig() {
        return config;
    }

    public static AuthConfig from(String type, String configJson) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        Map<String, String> config = mapper.readValue(configJson, new TypeReference<>() {});
        return new AuthConfig(AuthType.valueOf(type), config);
    }

    public void apply(HttpHeaders headers) {

        switch (type) {
            case BASIC -> {
                headers.setBasicAuth(
                        config.get("username"),
                        config.get("password")
                );
            }
            case BEARER -> headers.setBearerAuth(config.get("token"));
            case API_KEY -> headers.add(config.get("header"), config.get("value"));
            case NONE -> {}
        }
    }
}
