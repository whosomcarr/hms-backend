package com.data.base;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@SpringBootTest(
        properties = {
                // Disable actuator & metrics in tests to avoid
                // context load failures and unnecessary beans
                "management.endpoints.enabled-by-default=false",
                "management.metrics.export.defaults.enabled=false"
        }
)
@ActiveProfiles("test") // Ensures application-test.properties is used
public abstract class BaseIntegrationTest {

    @Autowired
    protected WebApplicationContext context;

    @Autowired
    protected ObjectMapper objectMapper;

    protected MockMvc mockMvc;

    /**
     * Builds MockMvc manually using the real WebApplicationContext.
     * This avoids dependency on @AutoConfigureMockMvc which caused issues
     * in your environment.
     */
    protected void setupMockMvc() {
        this.mockMvc = webAppContextSetup(context).build();
    }
}