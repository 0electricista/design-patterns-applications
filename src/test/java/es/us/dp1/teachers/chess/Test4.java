package es.us.dp1.teachers.chess;

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import es.us.dp1.teachers.chess.shop.ProductRepository;

@SpringBootTest
@Transactional
public class Test4 {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ProductRepository productRepository;

    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();
    }

    private String body(int productId, int quantity) {
        return "{\"productId\": " + productId + ", \"quantity\": " + quantity + "}";
    }

    @Test
    @WithMockUser(username = "player4", authorities = { "PLAYER" })
    void test4AddLineToCart() throws Exception {
        mockMvc.perform(post("/api/v1/orders/5/lines").contentType(MediaType.APPLICATION_JSON).content(body(1, 2)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.orderId", is(5)))
                .andExpect(jsonPath("$.productName", is("Tablero de torneo")))
                .andExpect(jsonPath("$.quantity", is(2)))
                .andExpect(jsonPath("$.unitPrice", is(35.0)))
                .andExpect(jsonPath("$.subtotal", is(70.0)));
        assertEquals(18, productRepository.findById(1).get().getStock(), "El stock debe reducirse");
    }

    @Test
    @WithMockUser(username = "player4", authorities = { "PLAYER" })
    void test4CanBuyAllRemainingStock() throws Exception {
        mockMvc.perform(post("/api/v1/orders/5/lines").contentType(MediaType.APPLICATION_JSON).content(body(6, 3)))
                .andExpect(status().isCreated());
        assertEquals(0, productRepository.findById(6).get().getStock());
    }

    @Test
    @WithMockUser(username = "player4", authorities = { "PLAYER" })
    void test4InvalidQuantity() throws Exception {
        mockMvc.perform(post("/api/v1/orders/5/lines").contentType(MediaType.APPLICATION_JSON).content(body(4, 1)))
                .andExpect(status().isBadRequest());
        mockMvc.perform(post("/api/v1/orders/5/lines").contentType(MediaType.APPLICATION_JSON).content(body(1, 0)))
                .andExpect(status().isBadRequest());
        assertEquals(20, productRepository.findById(1).get().getStock(), "El stock no debe cambiar");
    }

    @Test
    @WithMockUser(username = "player1", authorities = { "PLAYER" })
    void test4OrderNotInCart() throws Exception {
        mockMvc.perform(post("/api/v1/orders/2/lines").contentType(MediaType.APPLICATION_JSON).content(body(1, 1)))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(username = "player4", authorities = { "PLAYER" })
    void test4NotFound() throws Exception {
        mockMvc.perform(post("/api/v1/orders/999/lines").contentType(MediaType.APPLICATION_JSON).content(body(1, 1)))
                .andExpect(status().isNotFound());
        mockMvc.perform(post("/api/v1/orders/5/lines").contentType(MediaType.APPLICATION_JSON).content(body(999, 1)))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(username = "admin1", authorities = { "ADMIN" })
    void test4AdminIsForbidden() throws Exception {
        mockMvc.perform(post("/api/v1/orders/5/lines").contentType(MediaType.APPLICATION_JSON).content(body(1, 1)))
                .andExpect(status().isForbidden());
    }
}
