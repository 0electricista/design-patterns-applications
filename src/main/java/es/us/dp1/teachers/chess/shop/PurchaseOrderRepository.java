package es.us.dp1.teachers.chess.shop;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import es.us.dp1.teachers.chess.user.User;

public interface PurchaseOrderRepository extends CrudRepository<PurchaseOrder, Integer> {

    // Ejercicio 1: modifique esta consulta
    @Query("SELECT u FROM User u")
    List<User> findTopBuyers(List<OrderStatus> statuses, Double minSpent);
}
