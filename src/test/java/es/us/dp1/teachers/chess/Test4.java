package es.us.dp1.teachers.chess;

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
    void test4AdminGetsCoursesOrderedByStartDate() throws Exception {
        mockMvc.perform(get("/api/v1/coaches/2/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].title", is("Aperturas para principiantes")))
                .andExpect(jsonPath("$[0].level", is("BEGINNER")))
                .andExpect(jsonPath("$[0].numStudents", is(3)))
                .andExpect(jsonPath("$[1].title", is("Mates elementales")))
                .andExpect(jsonPath("$[1].numStudents", is(5)))
                .andExpect(jsonPath("$[2].title", is("Defensa siciliana")))
                .andExpect(jsonPath("$[2].numStudents", is(0)));
    }

    @Test
    @WithMockUser(username = "admin1", authorities = { "ADMIN" })
    void test4CoachWithoutCourses() throws Exception {
        mockMvc.perform(get("/api/v1/coaches/4/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", empty()));
    }

    @Test
    @WithMockUser(username = "admin1", authorities = { "ADMIN" })
    void test4NotFound() throws Exception {
        mockMvc.perform(get("/api/v1/coaches/9999/courses"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(username = "player1", authorities = { "PLAYER" })
    void test4PlayerIsForbidden() throws Exception {
        mockMvc.perform(get("/api/v1/coaches/2/courses"))
                .andExpect(status().isForbidden());
    }
}
