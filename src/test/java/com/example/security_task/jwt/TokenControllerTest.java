package com.example.security_task.jwt;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = TokenController.class)
@AutoConfigureMockMvc(addFilters = false)
class TokenControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JwtTokenService jwtTokenService;

    @Test
    void generateToken_returnsToken() throws Exception {
        when(jwtTokenService.generateToken("Sagar")).thenReturn("header.payload.signature");

        mockMvc.perform(get("/generate-token").queryParam("username", "Sagar"))
                .andExpect(status().isOk())
                .andExpect(content().string("header.payload.signature"));
    }

    @Test
    void generateToken_missingUsername_returns400() throws Exception {
        mockMvc.perform(get("/generate-token"))
                .andExpect(status().isBadRequest());
    }
}

