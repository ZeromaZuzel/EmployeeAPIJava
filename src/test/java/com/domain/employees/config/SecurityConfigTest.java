package com.domain.employees.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void requestWithoutLoginIsRejected() throws Exception {
        mockMvc.perform(get("/employees"))
                .andExpect(status().isUnauthorized())
                .andExpect(header().string("WWW-Authenticate", "Basic realm=\"Realm\""));
    }

    @Test
    void requestWithWrongPasswordIsRejected() throws Exception {
        mockMvc.perform(get("/employees").with(httpBasic("test-user", "wrong-password")))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void requestWithLoginPassesSecurity() throws Exception {
        // 404 until the employee endpoints exist: security let the request through
        mockMvc.perform(get("/employees").with(httpBasic("test-user", "test-password")))
                .andExpect(status().isNotFound());
    }

    @Test
    void apiDocsAreReachableWithoutLogin() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk());
    }

    @Test
    void swaggerUiIsReachableWithoutLogin() throws Exception {
        mockMvc.perform(get("/swagger-ui/index.html"))
                .andExpect(status().isOk());
    }

    @Test
    void responsesIncludeSecurityHeaders() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(header().string("X-Content-Type-Options", "nosniff"))
                .andExpect(header().string("X-Frame-Options", "DENY"))
                .andExpect(header().string("Content-Security-Policy",
                        "default-src 'self'; img-src 'self' data:; frame-ancestors 'none'"))
                .andExpect(header().string("Cache-Control", "no-cache, no-store, max-age=0, must-revalidate"));
    }

    @Test
    void loginDoesNotCreateSession() throws Exception {
        mockMvc.perform(get("/employees").with(httpBasic("test-user", "test-password")))
                .andExpect(header().doesNotExist("Set-Cookie"));
    }

}
