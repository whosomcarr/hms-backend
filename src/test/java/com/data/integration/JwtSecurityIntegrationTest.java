package com.data.integration;

import com.data.base.BaseIntegrationTest;
import com.data.model.User;
import com.data.model.UserRole;
import com.data.repository.UserRepository;
import com.data.utile.AuthTestUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class JwtSecurityIntegrationTest extends BaseIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void init() {
        // Initialize MockMvc before every test
        setupMockMvc();

        /**
         * Create test user only if it does not exist.
         * This prevents duplicate key issues when tests
         * run multiple times.
         */
        if (userRepository.findByEmail("user@test.com").isEmpty()) {
            User user = new User();
            user.setEmail("user@test.com");
            user.setPassword(passwordEncoder.encode("password"));
            user.setRole(UserRole.ROLE_USER);
            userRepository.save(user);
        }
    }

    @Test
    void shouldFailWhenAccessingProtectedApiWithoutToken() throws Exception {
        /**
         * No Authorization header is sent.
         * Spring Security should block this request.
         */
        mockMvc.perform(get("/api/user/profile"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void shouldAllowAccessWhenValidTokenProvided() throws Exception {

        // Obtain JWT token using real login endpoint
        String token = AuthTestUtil.loginAndGetToken(
                mockMvc, objectMapper, "user@test.com", "password"
        );

        /**
         * Authorization header format must be:
         * Authorization: Bearer <token>
         */
        mockMvc.perform(get("/api/user/profile")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }
}