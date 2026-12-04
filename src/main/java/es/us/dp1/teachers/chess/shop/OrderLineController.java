package es.us.dp1.teachers.chess.shop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.teachers.chess.exceptions.ResourceNotFoundException;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderLineController {

    private final ShopService shopService;

    @Autowired
    public OrderLineController(ShopService shopService) {
        this.shopService = shopService;
    }

    @PostMapping("/{orderId}/lines")
    @Transactional
    public ResponseEntity<OrderLineDTO> addLine(@PathVariable Integer orderId, @RequestBody NewOrderLineDTO request) {
        PurchaseOrder order = shopService.findOrderById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("PurchaseOrder", "id", orderId));
        Product product = shopService.findProductById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", request.productId()));

        // Ojo: el ExceptionHandlerController global convierte cualquier excepción no prevista en un 500,
        // así que devolvemos directamente el código de estado adecuado.
        if (order.getStatus() != OrderStatus.CART)
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        if (request.quantity() == null || request.quantity() <= 0 || request.quantity() > product.getStock())
            return ResponseEntity.badRequest().build();

        product.setStock(product.getStock() - request.quantity());
        shopService.saveProduct(product);

        OrderLine line = new OrderLine();
        line.setOrder(order);
        line.setProduct(product);
        line.setQuantity(request.quantity());
        line.setUnitPrice(product.getPrice());
        OrderLine saved = shopService.saveLine(line);
        return new ResponseEntity<>(OrderLineDTO.of(saved), HttpStatus.CREATED);
    }
}
