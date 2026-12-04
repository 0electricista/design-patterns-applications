import { render, screen, within, waitFor } from "../test-utils";
import userEvent from "@testing-library/user-event";
import { http, HttpResponse } from "msw";
import { server } from "../mocks/server";
import ShoppingCart from "./ShoppingCart";

const lines = [
    { id: 7, productName: "Reloj digital DGT", quantity: 2, unitPrice: 60.0, subtotal: 120.0 },
    { id: 10, productName: "Tablero de torneo", quantity: 1, unitPrice: 35.0, subtotal: 35.0 },
];

let deletedIds;

beforeEach(() => {
    deletedIds = [];
    server.use(
        http.get("*/api/v1/orders/5/lines", () => HttpResponse.json(lines)),
        http.get("*/api/v1/orders/8/lines", () => HttpResponse.json([])),
        http.delete("*/api/v1/orders/5/lines/:lineId", ({ params }) => {
            deletedIds.push(params.lineId);
            return new HttpResponse(null, { status: 204 });
        })
    );
});

describe("ShoppingCart", () => {
    test("muestra el título con el número de pedido", async () => {
        render(<ShoppingCart orderId={5} />);
        const heading = await screen.findByRole("heading", { level: 2 });
        expect(heading).toHaveTextContent("Carrito del pedido 5");
    });

    test("muestra una fila por línea con producto, cantidad y subtotal", async () => {
        render(<ShoppingCart orderId={5} />);
        const table = await screen.findByRole("table", { name: "cart" });
        await within(table).findByText("Reloj digital DGT");
        const headers = within(table).getAllByRole("columnheader").map((h) => h.textContent);
        expect(headers).toEqual(["Producto", "Cantidad", "Subtotal", "Acciones"]);
        const rows = within(table).getAllByRole("row");
        expect(rows).toHaveLength(3);
        const cells = within(rows[1]).getAllByRole("cell").map((c) => c.textContent);
        expect(cells.slice(0, 3)).toEqual(["Reloj digital DGT", "2", "120.00 €"]);
    });

    test("muestra el total del carrito", async () => {
        render(<ShoppingCart orderId={5} />);
        expect(await screen.findByText("Total: 155.00 €")).toBeInTheDocument();
    });

    test("elimina una línea al pulsar su botón y actualiza el total", async () => {
        const user = userEvent.setup();
        render(<ShoppingCart orderId={5} />);
        const button = await screen.findByRole("button", { name: "remove-7" });
        await user.click(button);
        await waitFor(() => expect(screen.queryByText("Reloj digital DGT")).not.toBeInTheDocument());
        expect(deletedIds).toEqual(["7"]);
        expect(screen.getByText("Total: 35.00 €")).toBeInTheDocument();
        expect(within(screen.getByRole("table", { name: "cart" })).getAllByRole("row")).toHaveLength(2);
    });

    test("muestra un mensaje si el carrito está vacío", async () => {
        render(<ShoppingCart orderId={8} />);
        expect(await screen.findByText("El carrito está vacío")).toBeInTheDocument();
        expect(screen.queryByRole("table")).not.toBeInTheDocument();
    });
});
