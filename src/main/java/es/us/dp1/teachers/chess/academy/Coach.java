package es.us.dp1.teachers.chess.academy;

import es.us.dp1.teachers.chess.model.NamedEntity;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Coach extends NamedEntity {

    @NotNull
    @Positive
    private Double hourlyRate;
}
