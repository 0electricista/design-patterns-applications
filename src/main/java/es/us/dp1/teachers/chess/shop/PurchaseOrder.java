package es.us.dp1.teachers.chess.shop;

import java.time.LocalDate;

import es.us.dp1.teachers.chess.model.BaseEntity;
import es.us.dp1.teachers.chess.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class PurchaseOrder extends BaseEntity {

    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "buyer_id")
    private User buyer;

    @NotNull
    private LocalDate orderDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
