package es.us.dp1.patrones.builder;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.jpatterns.gof.BuilderPattern;
import org.junit.jupiter.api.Test;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.ChessMatchType;
import es.us.dp1.patrones.ajedrez.IllegalMoveException;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.ajedrez.User;

class BuilderTest {

    private final User ana = new User("ana");
    private final User luis = new User("luis");
    private final ChessMatchBuilderDirector director = new ChessMatchBuilderDirector();

    @Test
    void annotations() {
        assertAnnotated(ChessMatchBuilder.class, BuilderPattern.Builder.class);
        assertAnnotated(StandardChessMatchBuilder.class, BuilderPattern.ConcreteBuilder.class);
        assertAnnotated(SpeedyChessMatchBuilder.class, BuilderPattern.ConcreteBuilder.class);
        assertAnnotated(ChessMatchBuilderDirector.class, BuilderPattern.Director.class);
        assertAnnotated(ChessMatch.class, BuilderPattern.Product.class);
    }

    @Test
    void fluentInterfaceReturnsTheSameBuilder() {
        ChessMatchBuilder builder = new StandardChessMatchBuilder();
        assertSame(builder, builder.withName("x"));
        assertSame(builder, builder.withCreator(ana));
        assertSame(builder, builder.withOpponent(luis));
        assertSame(builder, builder.withStart(LocalDateTime.now()));
    }

    @Test
    void standardMatchHasTheInitialPosition() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 11, 10, 0);
        ChessMatch match = new StandardChessMatchBuilder()
                .withName("Final").withCreator(ana).withOpponent(luis).withStart(start).build();

        assertEquals("Final", match.getName());
        assertEquals(ana, match.getCreator());
        assertEquals(luis, match.getOpponent());
        assertEquals(start, match.getStart());
        assertEquals(ChessMatchType.STANDARD, match.getType());
        assertEquals(600L, match.getTurnDuration());
        assertEquals(32, match.getBoard().getPieces().size());
        assertEquals(PieceType.KING, match.getBoard().getPieceAt(5, 1).getType());
        assertEquals(PieceColor.WHITE, match.getBoard().getPieceAt(5, 1).getColor());
        assertEquals(PieceType.QUEEN, match.getBoard().getPieceAt(4, 8).getType());
        assertEquals(PieceColor.BLACK, match.getBoard().getPieceAt(4, 8).getColor());
        for (int x = 1; x <= 8; x++) {
            assertEquals(PieceType.PAWN, match.getBoard().getPieceAt(x, 2).getType());
            assertEquals(PieceType.PAWN, match.getBoard().getPieceAt(x, 7).getType());
            assertNull(match.getBoard().getPieceAt(x, 4));
        }
        assertTrue(match.getBoard().getPieces().stream().allMatch(p -> p.getBoard() == match.getBoard()),
                "Cada pieza debe apuntar a su tablero");
    }

    @Test
    void startDefaultsToNow() {
        ChessMatch match = new StandardChessMatchBuilder().withCreator(ana).withOpponent(luis).build();
        assertNotNull(match.getStart());
    }

    @Test
    void cannotBuildWithoutPlayers() {
        assertThrows(IllegalMoveException.class, () -> new StandardChessMatchBuilder().withCreator(ana).build());
    }

    @Test
    void speedyMatch() {
        ChessMatch match = new SpeedyChessMatchBuilder().withCreator(ana).withOpponent(luis).build();
        assertEquals(ChessMatchType.SPEEDY, match.getType());
        assertEquals(120L, match.getTurnDuration());
        assertEquals(32, match.getBoard().getPieces().size());
    }

    @Test
    void directorChoosesTheBuilder() {
        assertInstanceOf(StandardChessMatchBuilder.class, director.ofType(ChessMatchType.STANDARD));
        assertInstanceOf(SpeedyChessMatchBuilder.class, director.ofType(ChessMatchType.SPEEDY));
        assertThrows(IllegalArgumentException.class, () -> director.ofType(null));
        ChessMatch speedy = director.ofType(ChessMatchType.SPEEDY).withCreator(ana).withOpponent(luis).build();
        assertEquals(ChessMatchType.SPEEDY, speedy.getType());
    }
}
