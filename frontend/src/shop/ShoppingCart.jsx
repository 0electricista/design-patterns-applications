import { useEffect, useState } from "react";
import tokenService from "../services/token.service";

export default function ShoppingCart({ orderId }) {
    const [lines, setLines] = useState(null);
    const jwt = tokenService.getLocalAccessToken();

    useEffect(() => {
        fetch(`/api/v1/orders/${orderId}/lines`, {
            headers: { Authorization: `Bearer ${jwt}` },
        })
            .then((response) => response.json())
            .then((data) => setLines(data));
    }, [orderId, jwt]);

    function removeLine(lineId) {
        fetch(`/api/v1/orders/${orderId}/lines/${lineId}`, {
            method: "DELETE",
            headers: { Authorization: `Bearer ${jwt}` },
        }).then((response) => {
            if (response.ok) setLines(lines.filter((l) => l.id !== lineId));
        });
    }

    if (lines === null) return <p>Cargando...</p>;

    const total = lines.reduce((acc, l) => acc + l.subtotal, 0);

    return (
        <div>
            <h2>Carrito del pedido {orderId}</h2>
            {lines.length === 0 ? (
                <p>El carrito está vacío</p>
            ) : (
                <table aria-label="cart">
                    <thead>
                        <tr>
                            <th>Producto</th>
                            <th>Cantidad</th>
                            <th>Subtotal</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        {lines.map((l) => (
                            <tr key={l.id}>
                                <td>{l.productName}</td>
                                <td>{l.quantity}</td>
                                <td>{l.subtotal.toFixed(2)} €</td>
                                <td>
                                    <button aria-label={`remove-${l.id}`} onClick={() => removeLine(l.id)}>
                                        Eliminar
                                    </button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            )}
            <p>Total: {total.toFixed(2)} €</p>
        </div>
    );
}
