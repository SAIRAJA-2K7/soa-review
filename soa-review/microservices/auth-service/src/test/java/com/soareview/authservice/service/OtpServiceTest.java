package com.soareview.authservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import org.mockito.ArgumentCaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OtpServiceTest {

    @Mock
    private EmailDeliveryService emailDeliveryService;

    private OtpService otpService;

    @BeforeEach
    void setUp() {
        otpService = new OtpService(emailDeliveryService, 300);
    }

    @Test
    void sendOtp_shouldSendEmail() {
        otpService.sendOtp("candidate@example.com", "123456");

        ArgumentCaptor<String> body = ArgumentCaptor.forClass(String.class);
        verify(emailDeliveryService).sendText(
                eq("candidate@example.com"),
                eq("TalentSync verification code"),
                body.capture());
        assertThat(body.getValue()).contains("123456").contains("5 minutes");
    }

    @Test
    void sendOtp_shouldReportDeliveryFailure() {
        doThrow(new EmailDeliveryException("provider unavailable"))
                .when(emailDeliveryService)
                .sendText(eq("candidate@example.com"), eq("TalentSync verification code"), anyString());

        assertThatThrownBy(() -> otpService.sendOtp("candidate@example.com", "123456"))
                .isInstanceOf(ResponseStatusException.class)
                .extracting(exception -> ((ResponseStatusException) exception).getStatusCode())
                .isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
    }
}
