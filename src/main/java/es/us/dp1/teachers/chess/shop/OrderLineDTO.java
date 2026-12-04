package es.us.dp1.teachers.chess.shop;

public record OrderLineDTO(Integer id, Integer orderId, String productName, Integer quantity, Double unitPrice,
        Double subtotal) {

    public static OrderLineDTO of(OrderLine line) {
        return new OrderLineDTO(line.getId(), line.getOrder().getId(), line.getProduct().getName(),
                line.getQuantity(), line.getUnitPrice(), line.getQuantity() * line.getUnitPrice());
    }
}
