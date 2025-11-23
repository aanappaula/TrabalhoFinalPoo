package com.fastresume.fastresume.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GeminiAPI {

    @Value("${gemini.api.key}")
    private String key;

    public String getKey() {
        return key;
    }
}
