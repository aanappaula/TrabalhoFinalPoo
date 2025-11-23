package com.fastresume.fastresume.service;

import com.fastresume.fastresume.config.GeminiAPI;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.web.client.RestTemplate;

@Service
public class IAService {

    private final RestTemplate restTemplate;
    private final GeminiAPI geminiAPI;
    private final ObjectMapper mapper = new ObjectMapper();

    public IAService(RestTemplateBuilder builder, GeminiAPI geminiAPI) {
        this.restTemplate = builder.build();
        this.geminiAPI = geminiAPI;
    }

    public String gerarResumo(String textoOriginal) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("x-goog-api-key", geminiAPI.getKey());

            ObjectNode root = mapper.createObjectNode();
            var contents = root.putArray("contents");
            var item = contents.addObject();
            var parts = item.putArray("parts");
            parts.addObject().put("text",
                    "Resuma o seguinte texto de forma clara, curta e objetiva. Não invente nada:\n\n" +
                            textoOriginal
            );

            String jsonBody = mapper.writeValueAsString(root);

            HttpEntity<String> request = new HttpEntity<>(jsonBody, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash-lite:generateContent",
                    HttpMethod.POST,
                    request,
                    String.class
            );

            JsonNode json = mapper.readTree(response.getBody());

            JsonNode textNode =
                    json.path("candidates").get(0)
                            .path("content").path("parts").get(0)
                            .path("text");

            return textNode.asText().trim();

        } catch (Exception e) {
            e.printStackTrace();
            return "Erro ao gerar resumo.";
        }
    }
}
