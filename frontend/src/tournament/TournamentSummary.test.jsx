import { render, screen, within } from "../test-utils";
import { http, HttpResponse } from "msw";
import { server } from "../mocks/server";
import TournamentSummary from "./TournamentSummary";

const sevillaOpen = {
    tournamentName: "Sevilla Open 2026",
    city: "Sevilla",
    status: "FINISHED",
    numPlayers: 4,
    players: ["player1", "player2", "player3", "player4"],
    collectedFees: 80.0,
};

const escolar = {
    tournamentName: "Torneo Escolar Huelva",
    city: "Huelva",
    status: "OPEN",
    numPlayers: 0,
    players: [],
    collectedFees: 0.0,
};

beforeEach(() => {
    server.use(
        http.get("*/api/v1/tournaments/1/summary", () => HttpResponse.json(sevillaOpen)),
        http.get("*/api/v1/tournaments/6/summary", () => HttpResponse.json(escolar)),
        http.get("*/api/v1/tournaments/999/summary", () =>
            HttpResponse.json({ message: "Tournament not found" }, { status: 404 })
        )
    );
});

describe("TournamentSummary", () => {
    test("muestra el nombre del torneo como título h1", async () => {
        render(<TournamentSummary id={1} />);
        const heading = await screen.findByRole("heading", { level: 1 });
        expect(heading).toHaveTextContent("Sevilla Open 2026");
    });

    test("muestra la ciudad y el estado", async () => {
        render(<TournamentSummary id={1} />);
        expect(await screen.findByText("Ciudad: Sevilla")).toBeInTheDocument();
        expect(screen.getByText("Estado: FINISHED")).toBeInTheDocument();
    });

    test("muestra la lista de jugadores inscritos", async () => {
        render(<TournamentSummary id={1} />);
        const list = await screen.findByRole("list", { name: "players" });
        const items = within(list).getAllByRole("listitem");
        expect(items).toHaveLength(4);
        expect(items[0]).toHaveTextContent("player1");
        expect(items[3]).toHaveTextContent("player4");
    });

    test("muestra la recaudación con dos decimales", async () => {
        render(<TournamentSummary id={1} />);
        expect(await screen.findByText("Recaudación: 80.00 €")).toBeInTheDocument();
    });

    test("muestra un mensaje si no hay jugadores", async () => {
        render(<TournamentSummary id={6} />);
        expect(await screen.findByText("No hay jugadores inscritos")).toBeInTheDocument();
        expect(screen.queryByRole("list", { name: "players" })).not.toBeInTheDocument();
    });

    test("muestra una alerta si el torneo no existe", async () => {
        render(<TournamentSummary id={999} />);
        const alert = await screen.findByRole("alert");
        expect(alert).toHaveTextContent("Torneo no encontrado");
        expect(screen.queryByRole("heading", { level: 1 })).not.toBeInTheDocument();
    });
});
