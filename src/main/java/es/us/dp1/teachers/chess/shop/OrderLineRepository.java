package es.us.dp1.teachers.chess.shop;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface OrderLineRepository extends CrudRepository<OrderLine, Integer> {

    List<OrderLine> findByOrderId(Integer orderId);
}
