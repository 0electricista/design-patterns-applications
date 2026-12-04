import { useEffect, useState } from "react";
import tokenService from "../services/token.service";

export default function TournamentSummary({ id }) {
    const [summary, setSummary] = useState(null);
    const [error, setError] = useState(null);

    useEffect(() => {
        const jwt = tokenService.getLocalAccessToken();
        fetch(`/api/v1/tournaments/${id}/summary`, {
            headers: { Authorization: `Bearer ${jwt}`, "Content-Type": "application/json" },
        })
            .then((response) => {
                if (!response.ok) throw new Error("Torneo no encontrado");
                return response.json();
            })
            .then((data) => setSummary(data))
            .catch((e) => setError(e.message));
    }, [id]);

    if (error) return <div role="alert">{error}</div>;
    if (!summary) return <p>Cargando...</p>;

    return (
        <div>
            <h1>{summary.tournamentName}</h1>
            <p>Ciudad: {summary.city}</p>
            <p>Estado: {summary.status}</p>
            {summary.players.length === 0 ? (
                <p>No hay jugadores inscritos</p>
            ) : (
                <ul aria-label="players">
                    {summary.players.map((p) => (
                        <li key={p}>{p}</li>
                    ))}
                </ul>
            )}
            <p>Recaudación: {summary.collectedFees.toFixed(2)} €</p>
        </div>
    );
}
