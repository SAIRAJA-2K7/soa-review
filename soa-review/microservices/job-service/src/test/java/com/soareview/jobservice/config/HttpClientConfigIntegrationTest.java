package com.soareview.jobservice.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@SpringBootTest
class HttpClientConfigIntegrationTest {

    @Autowired
    private RestTemplate restTemplate;

    @Test
    void callsRailwayPrivateServiceUrlDirectlyInsteadOfResolvingItAsAServiceId() {
        String serviceUrl = "http://application-service.railway.internal:8084/api/internal/jobs/1";
        MockRestServiceServer server = MockRestServiceServer.bindTo(restTemplate).build();
        server.expect(requestTo(serviceUrl)).andRespond(withSuccess());

        assertThat(restTemplate.getForEntity(serviceUrl, Void.class).getStatusCode())
                .isEqualTo(HttpStatus.OK);
        server.verify();
    }
}
