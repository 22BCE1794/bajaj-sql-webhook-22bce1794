package com.example.autosql.client;

import com.example.autosql.dto.SubmitRequest;
import com.example.autosql.dto.WebhookRequest;
import com.example.autosql.dto.WebhookResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

@Component
public class WebhookClient {
    private static final Logger log = LoggerFactory.getLogger(WebhookClient.class);

    private final RestTemplate restTemplate;

    @Value("${hiring.baseUrl}")
    private String baseUrl;
    @Value("${hiring.generatePath}")
    private String generatePath;
    @Value("${hiring.submitPath}")
    private String submitPath;

    public WebhookClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public WebhookResponse generateWebhook(WebhookRequest request) {
        String url = baseUrl + generatePath;
        log.debug("POST {} -> {}", url, request);
        try {
            ResponseEntity<WebhookResponse> resp = restTemplate.postForEntity(url, request, WebhookResponse.class);
            if (resp.getStatusCode().is2xxSuccessful() && resp.getBody() != null) {
                return resp.getBody();
            }
            throw new RuntimeException("Empty response from generateWebhook: " + resp.getStatusCode());
        } catch (HttpStatusCodeException ex) {
            log.error("generateWebhook failed: status={} body={}", ex.getStatusCode(), ex.getResponseBodyAsString());
            throw ex;
        }
    }

    public void submitFinalQuery(String webhookUrl, String accessToken, SubmitRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // per spec: token as-is, no 'Bearer ' prefix
        headers.set("Authorization", accessToken);
        HttpEntity<SubmitRequest> entity = new HttpEntity<>(request, headers);

        String url = (webhookUrl != null && !webhookUrl.isBlank()) ? webhookUrl : baseUrl + submitPath;
        log.debug("POST {} -> {}", url, request);
        try {
            ResponseEntity<String> resp = restTemplate.postForEntity(url, entity, String.class);
            log.info("Submit status: {} body: {}", resp.getStatusCode(), resp.getBody());
        } catch (HttpStatusCodeException ex) {
            log.error("submitFinalQuery failed: status={} body={}", ex.getStatusCode(), ex.getResponseBodyAsString());
            throw ex;
        }
    }
}
