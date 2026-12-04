package es.us.dp1.teachers.chess.shop;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShopService {

    private final ProductRepository productRepository;
    private final PurchaseOrderRepository orderRepository;
    private final OrderLineRepository lineRepository;

    @Autowired
    public ShopService(ProductRepository productRepository, PurchaseOrderRepository orderRepository,
            OrderLineRepository lineRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.lineRepository = lineRepository;
    }

    @Transactional(readOnly = true)
    public Optional<Product> findProductById(Integer id) {
        return productRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<PurchaseOrder> findOrderById(Integer id) {
        return orderRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<OrderLine> findLinesByOrder(Integer orderId) {
        return lineRepository.findByOrderId(orderId);
    }

    @Transactional
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public OrderLine saveLine(OrderLine line) {
        return lineRepository.save(line);
    }

    @Transactional(readOnly = true)
    public List<es.us.dp1.teachers.chess.user.User> getTopBuyers(List<OrderStatus> statuses, Double minSpent) {
        return orderRepository.findTopBuyers(statuses, minSpent);
    }
}
