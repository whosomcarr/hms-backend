package com.data.integration;

import com.data.base.BaseIntegrationTest;
import com.data.dto.room.RoomRequestDto;
import com.data.model.User;
import com.data.model.UserRole;
import com.data.repository.UserRepository;
import com.data.utile.AuthTestUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class RoomIntegrationTest extends BaseIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void init() {
        setupMockMvc();

        /**
         * Ensure ADMIN user exists for admin-only endpoints.
         * Role is critical because endpoint is protected
         * by ROLE_ADMIN.
         */
        if (userRepository.findByEmail("admin@test.com").isEmpty()) {
            User admin = new User();
            admin.setEmail("admin@test.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(UserRole.ROLE_ADMIN);
            userRepository.save(admin);
        }
    }

    @Test
    void adminShouldBeAbleToAddRoom() throws Exception {

        // Login as admin and fetch JWT
        String token = AuthTestUtil.loginAndGetToken(
                mockMvc, objectMapper, "admin@test.com", "admin123"
        );

        /**
         * DTO represents request body.
         * Validation annotations will be triggered automatically.
         */
        RoomRequestDto dto = new RoomRequestDto();
        dto.setRoomNumber("101");
        dto.setRoomType("DELUXE");
        dto.setPricePerNight(2500.0);
        dto.setCapacity(5);
//        dto.setAvailable(true);

        /**
         * Admin-only endpoint.
         * Token must contain ROLE_ADMIN, otherwise 403 Forbidden.
         */
        mockMvc.perform(post("/api/admin/rooms")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }
}