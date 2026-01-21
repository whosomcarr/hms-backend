package com.data.utile;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class AuthTestUtil {

    /**
     * Performs login using real /api/auth/login endpoint
     * and extracts JWT token from the response.
     *
     * This keeps authentication logic OUT of test cases,
     * making tests clean and readable.
     */
    public static String loginAndGetToken(
            MockMvc mockMvc,
            ObjectMapper objectMapper,
            String email,
            String password
    ) throws Exception {

        // Login request payload
        Map<String, String> login = new HashMap<>();
        login.put("email", email);
        login.put("password", password);

        // Perform login and expect HTTP 200
        String response = mockMvc.perform(
                        post("/api/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(login))
                )
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        // Parse JSON response to extract token
        JsonNode json = objectMapper.readTree(response);
        return json.get("token").asText();
    }
}