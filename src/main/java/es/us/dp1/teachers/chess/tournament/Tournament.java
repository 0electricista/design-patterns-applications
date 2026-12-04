package es.us.dp1.teachers.chess.tournament;

import java.time.LocalDate;

import es.us.dp1.teachers.chess.model.NamedEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Tournament extends NamedEntity {

    @NotNull
    private LocalDate startDate;

    @NotBlank
    private String city;

    @NotNull
    @Min(2)
    private Integer maxPlayers;

    @NotNull
    @PositiveOrZero
    private Double entryFee;

    @NotNull
    @Enumerated(EnumType.STRING)
    private TournamentStatus status;
}
