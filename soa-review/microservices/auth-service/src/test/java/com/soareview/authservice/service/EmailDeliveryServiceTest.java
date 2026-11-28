package com.soareview.authservice.service;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.header;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class EmailDeliveryServiceTest {

    @Test
    void sendsTextEmailThroughBrevoHttpsApi() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        EmailDeliveryService emailDeliveryService =
                new EmailDeliveryService(builder, "test-api-key", "sender@example.com", "TalentSync");

        server.expect(requestTo("https://api.brevo.com/v3/smtp/email"))
                .andExpect(method(HttpMethod.POST))
                .andExpect(header("api-key", "test-api-key"))
                .andExpect(content().json("""
                        {
                          "sender": {"name": "TalentSync", "email": "sender@example.com"},
                          "to": [{"email": "candidate@example.com"}],
                          "subject": "Verification code",
                          "textContent": "Your code is 123456"
                        }
                        """))
                .andRespond(withSuccess("{}", MediaType.APPLICATION_JSON));

        emailDeliveryService.sendText(
                "candidate@example.com", "Verification code", "Your code is 123456");

        server.verify();
    }

    @Test
    void reportsProviderRejectionWithoutExposingResponseBody() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        EmailDeliveryService emailDeliveryService =
                new EmailDeliveryService(builder, "test-api-key", "sender@example.com", "TalentSync");
        server.expect(requestTo("https://api.brevo.com/v3/smtp/email"))
                .andRespond(withStatus(HttpStatus.UNAUTHORIZED));

        assertThatThrownBy(() -> emailDeliveryService.sendText(
                "candidate@example.com", "Verification code", "Your code is 123456"))
                .isInstanceOf(EmailDeliveryException.class);
        server.verify();
    }

    @Test
    void rejectsMissingProviderConfigurationBeforeSending() {
        EmailDeliveryService emailDeliveryService =
                new EmailDeliveryService(RestClient.builder(), "", "", "TalentSync");

        assertThatThrownBy(() -> emailDeliveryService.sendText(
                "candidate@example.com", "Verification code", "Your code is 123456"))
                .isInstanceOf(EmailDeliveryException.class);
    }
}
