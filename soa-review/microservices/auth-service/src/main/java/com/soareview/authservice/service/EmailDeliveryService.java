package com.soareview.authservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;

@Service
public class EmailDeliveryService {

    private static final Logger log = LoggerFactory.getLogger(EmailDeliveryService.class);
    private static final String BREVO_EMAIL_API = "https://api.brevo.com/v3/smtp/email";

    private final RestClient restClient;
    private final String apiKey;
    private final String senderEmail;
    private final String senderName;

    public EmailDeliveryService(
            RestClient.Builder restClientBuilder,
            @Value("${brevo.api-key:}") String apiKey,
            @Value("${brevo.sender-email:}") String senderEmail,
            @Value("${brevo.sender-name:TalentSync}") String senderName) {
        this.restClient = restClientBuilder.build();
        this.apiKey = apiKey;
        this.senderEmail = senderEmail;
        this.senderName = senderName;
    }

    public void sendText(String recipient, String subject, String text) {
        if (apiKey.isBlank() || senderEmail.isBlank()) {
            log.warn("Brevo email delivery is not configured");
            throw new EmailDeliveryException("Transactional email provider is not configured");
        }

        EmailRequest request = new EmailRequest(
                new Sender(senderName, senderEmail),
                List.of(new Recipient(recipient)),
                subject,
                text);

        try {
            restClient.post()
                    .uri(BREVO_EMAIL_API)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("api-key", apiKey)
                    .body(request)
                    .retrieve()
                    .toBodilessEntity();
            log.info("Transactional email accepted by provider");
        } catch (RestClientResponseException exception) {
            log.warn("Brevo email API returned HTTP {}", exception.getStatusCode().value());
            throw new EmailDeliveryException("Transactional email provider rejected the request", exception);
        } catch (RestClientException exception) {
            log.warn("Brevo email API request failed ({})", exception.getClass().getSimpleName());
            throw new EmailDeliveryException("Transactional email provider request failed", exception);
        }
    }

    private record Sender(String name, String email) {
    }

    private record Recipient(String email) {
    }

    private record EmailRequest(Sender sender, List<Recipient> to, String subject, String textContent) {
    }
}
