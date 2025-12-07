package com.revhub.testing;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:mysql://localhost:3307/revhub_test",
    "spring.kafka.bootstrap-servers=localhost:9093"
})
public class UserServiceIntegrationTest {

    private TestRestTemplate restTemplate = new TestRestTemplate();
    private String baseUrl = "http://localhost:8081";

    @Test
    public void testUserRegistration() {
        String registerRequest = """
            {
                "username": "testuser",
                "email": "test@example.com",
                "password": "password123",
                "firstName": "Test",
                "lastName": "User"
            }
            """;

        ResponseEntity<String> response = restTemplate.postForEntity(
            "http://localhost:8088/api/users/register", 
            registerRequest, 
            String.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    }

    @Test
    public void testUserLogin() {
        String loginRequest = """
            {
                "username": "testuser",
                "password": "password123"
            }
            """;

        ResponseEntity<String> response = restTemplate.postForEntity(
            "http://localhost:8088/api/users/login", 
            loginRequest, 
            String.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    public void testServiceHealth() {
        ResponseEntity<String> response = restTemplate.getForEntity(
            "http://localhost:8088/actuator/health", 
            String.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("UP");
    }
}