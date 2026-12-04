package es.us.dp1.teachers.chess.shop;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import es.us.dp1.teachers.chess.user.User;

public interface PurchaseOrderRepository extends CrudRepository<PurchaseOrder, Integer> {

    @Query("""
            SELECT l.order.buyer FROM OrderLine l
            WHERE l.order.status IN ?1
            GROUP BY l.order.buyer
            HAVING SUM(l.quantity * l.unitPrice) >= ?2
            ORDER BY SUM(l.quantity * l.unitPrice) DESC
            """)
    List<User> findTopBuyers(List<OrderStatus> statuses, Double minSpent);
}
