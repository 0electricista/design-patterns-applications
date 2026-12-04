package es.us.dp1.teachers.chess.tournament;

import java.time.LocalDate;

import es.us.dp1.teachers.chess.model.BaseEntity;
import es.us.dp1.teachers.chess.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Registration extends BaseEntity {

    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "tournament_id")
    private Tournament tournament;

    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "player_id")
    private User player;

    @NotNull
    private LocalDate registrationDate;

    @NotNull
    @Min(0)
    private Integer eloAtRegistration;
}
