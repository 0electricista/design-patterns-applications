package es.us.dp1.teachers.chess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.us.dp1.teachers.chess.shop.OrderLineRepository;
import es.us.dp1.teachers.chess.shop.OrderStatus;
import es.us.dp1.teachers.chess.shop.ProductRepository;
import es.us.dp1.teachers.chess.shop.PurchaseOrderRepository;
import es.us.dp1.teachers.chess.shop.ShopService;
import es.us.dp1.teachers.chess.user.User;

@DataJpaTest
public class Test1 {

    private static final List<OrderStatus> COMPLETED = List.of(OrderStatus.PAID, OrderStatus.SHIPPED,
            OrderStatus.DELIVERED);

    @Autowired
    PurchaseOrderRepository orderRepository;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    OrderLineRepository lineRepository;

    private List<String> usernames(List<User> users) {
        return users.stream().map(User::getUsername).toList();
    }

    @Test
    void test1TopBuyersOrderedBySpending() {
        assertEquals(List.of("player1", "player3", "player2"),
                usernames(orderRepository.findTopBuyers(COMPLETED, 50.0)));
    }

    @Test
    void test1MinSpentIsInclusive() {
        assertEquals(List.of("player1", "player3"), usernames(orderRepository.findTopBuyers(COMPLETED, 110.0)));
    }

    @Test
    void test1OnlyGivenStatusesCount() {
        assertEquals(List.of("player1", "player2"),
                usernames(orderRepository.findTopBuyers(List.of(OrderStatus.DELIVERED), 50.0)));
        assertEquals(List.of("player4", "player2"),
                usernames(orderRepository.findTopBuyers(List.of(OrderStatus.CART, OrderStatus.CANCELLED), 0.0)));
    }

    @Test
    void test1NoResults() {
        assertTrue(orderRepository.findTopBuyers(COMPLETED, 200.0).isEmpty());
    }

    @Test
    void test1ServiceDelegatesToRepository() throws Exception {
        ShopService service = new ShopService(productRepository, orderRepository, lineRepository);
        Method m = Arrays.stream(service.getClass().getMethods())
                .filter(x -> x.getName().equals("getTopBuyers"))
                .findFirst().orElse(null);
        assertNotNull(m, "Debe existir el método getTopBuyers en ShopService");
        Object result = m.invoke(service, COMPLETED, 50.0);
        assertEquals(orderRepository.findTopBuyers(COMPLETED, 50.0), result);
    }
}
