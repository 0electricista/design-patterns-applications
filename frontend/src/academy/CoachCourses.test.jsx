import { render, screen, within } from "../test-utils";
import userEvent from "@testing-library/user-event";
import { http, HttpResponse } from "msw";
import { server } from "../mocks/server";
import CoachCourses from "./CoachCourses";

const pabloCourses = [
    { title: "Aperturas para principiantes", level: "BEGINNER", numStudents: 3 },
    { title: "Mates elementales", level: "BEGINNER", numStudents: 5 },
    { title: "Defensa siciliana", level: "INTERMEDIATE", numStudents: 0 },
];

beforeEach(() => {
    server.use(
        http.get("*/api/v1/coaches/2/courses", () => HttpResponse.json(pabloCourses)),
        http.get("*/api/v1/coaches/4/courses", () => HttpResponse.json([]))
    );
});

describe("CoachCourses", () => {
    test("muestra una tabla con las cabeceras correctas", async () => {
        render(<CoachCourses coachId={2} />);
        const table = await screen.findByRole("table", { name: "courses" });
        const headers = within(table).getAllByRole("columnheader");
        expect(headers.map((h) => h.textContent)).toEqual(["Título", "Nivel", "Alumnos"]);
    });

    test("muestra una fila por curso", async () => {
        render(<CoachCourses coachId={2} />);
        const table = await screen.findByRole("table", { name: "courses" });
        expect(await within(table).findByText("Mates elementales")).toBeInTheDocument();
        const rows = within(table).getAllByRole("row");
        expect(rows).toHaveLength(4);
        expect(within(rows[1]).getAllByRole("cell").map((c) => c.textContent)).toEqual([
            "Aperturas para principiantes",
            "BEGINNER",
            "3",
        ]);
    });

    test("filtra los cursos por nivel con el desplegable", async () => {
        const user = userEvent.setup();
        render(<CoachCourses coachId={2} />);
        const table = await screen.findByRole("table", { name: "courses" });
        await within(table).findByText("Mates elementales");

        const select = screen.getByRole("combobox", { name: "level-filter" });
        await user.selectOptions(select, "INTERMEDIATE");
        let rows = within(table).getAllByRole("row");
        expect(rows).toHaveLength(2);
        expect(within(rows[1]).getByText("Defensa siciliana")).toBeInTheDocument();

        await user.selectOptions(select, "ADVANCED");
        rows = within(table).getAllByRole("row");
        expect(rows).toHaveLength(1);

        await user.selectOptions(select, "ALL");
        expect(within(table).getAllByRole("row")).toHaveLength(4);
    });

    test("el desplegable tiene las cuatro opciones", async () => {
        render(<CoachCourses coachId={2} />);
        const select = await screen.findByRole("combobox", { name: "level-filter" });
        const options = within(select).getAllByRole("option").map((o) => o.value);
        expect(options).toEqual(["ALL", "BEGINNER", "INTERMEDIATE", "ADVANCED"]);
    });

    test("muestra un mensaje si el entrenador no tiene cursos", async () => {
        render(<CoachCourses coachId={4} />);
        expect(await screen.findByText("Este entrenador no tiene cursos")).toBeInTheDocument();
        expect(screen.queryByRole("table")).not.toBeInTheDocument();
    });
});
