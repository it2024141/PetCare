package com.petcare.app;

import java.net.URI;
import java.net.http.*;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
        "spring.datasource.url=jdbc:h2:mem:petcare_api;MODE=MySQL",
        "spring.datasource.username=sa", "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop", "spring.jpa.show-sql=false"
})
class RestAuthTests {
    @LocalServerPort int port;
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper json = new ObjectMapper();

    private HttpRequest request(String path, String token, String body) {
        var builder = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/api/" + path));
        if (token != null) builder.header("Authorization", "Bearer " + token);
        if (body != null) builder.header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(body));
        return builder.build();
    }

    private JsonNode call(String path, String token, String body, int expected) throws Exception {
        var response = client.send(request(path, token, body), HttpResponse.BodyHandlers.ofString());
        assertEquals(expected, response.statusCode(), path);
        assertTrue(response.headers().allValues("Set-Cookie").isEmpty());
        var data = json.readTree(response.body());
        if (expected >= 400) assertEquals(expected, data.get("status").asInt());
        return data;
    }

    private String login(String account) throws Exception {
        var data = call("auth/login", null,
                "{\"email\":\"" + account + "@petcare.test\",\"password\":\"demo12345\"}", 200);
        return data.get("accessToken").asString();
    }

    @Test
    void rejectsMissingOrInvalidCredentials() throws Exception {
        call("auth/me", null, null, 401);
        call("auth/me", "invalid", null, 401);
        call("auth/login", null, "{}", 400);
        call("auth/login", null, "{\"email\":\"owner@petcare.test\",\"password\":\"wrong\"}", 401);
    }

    @Test
    void authenticatesBothRolesWithoutSession() throws Exception {
        for (String name : new String[]{"owner", "vet"}) {
            var token = login(name);
            var me = call("auth/me", token, null, 200);
            assertEquals(name + "@petcare.test", me.get("email").asString());
            assertEquals(1, me.get("roles").size());
            assertEquals("ROLE_" + name.toUpperCase(java.util.Locale.ROOT), me.get("roles").get(0).asString());
            assertFalse(me.has("password"));
            call("auth/me", null, null, 401);
        }
    }
}
