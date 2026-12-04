package es.us.dp1.teachers.chess;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
@Transactional
public class Test4 {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();
    }

    @Test
    @WithMockUser(username = "admin1", authorities = { "ADMIN" })
    void test4AdminGetsSummary() throws Exception {
        mockMvc.perform(get("/api/v1/tournaments/1/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tournamentName", is("Sevilla Open 2026")))
                .andExpect(jsonPath("$.city", is("Sevilla")))
                .andExpect(jsonPath("$.status", is("FINISHED")))
                .andExpect(jsonPath("$.numPlayers", is(4)))
                .andExpect(jsonPath("$.players", containsInAnyOrder("player1", "player2", "player3", "player4")))
                .andExpect(jsonPath("$.collectedFees", is(80.0)));
    }

    @Test
    @WithMockUser(username = "player1", authorities = { "PLAYER" })
    void test4PlayerGetsSummary() throws Exception {
        mockMvc.perform(get("/api/v1/tournaments/3/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tournamentName", is("Memorial Capablanca")))
                .andExpect(jsonPath("$.players", hasSize(5)))
                .andExpect(jsonPath("$.collectedFees", is(175.0)));
    }

    @Test
    @WithMockUser(username = "player1", authorities = { "PLAYER" })
    void test4TournamentWithoutPlayers() throws Exception {
        mockMvc.perform(get("/api/v1/tournaments/6/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numPlayers", is(0)))
                .andExpect(jsonPath("$.players", empty()))
                .andExpect(jsonPath("$.collectedFees", is(0.0)));
    }

    @Test
    @WithMockUser(username = "admin1", authorities = { "ADMIN" })
    void test4NotFound() throws Exception {
        mockMvc.perform(get("/api/v1/tournaments/9999/summary"))
                .andExpect(status().isNotFound());
    }

    @Test
    void test4AnonymousIsRejected() throws Exception {
        mockMvc.perform(get("/api/v1/tournaments/1/summary"))
                .andExpect(status().isUnauthorized());
    }
}
