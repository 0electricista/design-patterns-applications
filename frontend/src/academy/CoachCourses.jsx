import { useEffect, useState } from "react";
import tokenService from "../services/token.service";

export default function CoachCourses({ coachId }) {
    const [courses, setCourses] = useState(null);
    const [level, setLevel] = useState("ALL");

    useEffect(() => {
        const jwt = tokenService.getLocalAccessToken();
        fetch(`/api/v1/coaches/${coachId}/courses`, {
            headers: { Authorization: `Bearer ${jwt}` },
        })
            .then((response) => response.json())
            .then((data) => setCourses(data));
    }, [coachId]);

    if (courses === null) return <p>Cargando...</p>;
    if (courses.length === 0) return <p>Este entrenador no tiene cursos</p>;

    const visible = level === "ALL" ? courses : courses.filter((c) => c.level === level);

    return (
        <div>
            <select aria-label="level-filter" value={level} onChange={(e) => setLevel(e.target.value)}>
                <option value="ALL">Todos</option>
                <option value="BEGINNER">Principiante</option>
                <option value="INTERMEDIATE">Intermedio</option>
                <option value="ADVANCED">Avanzado</option>
            </select>
            <table aria-label="courses">
                <thead>
                    <tr>
                        <th>Título</th>
                        <th>Nivel</th>
                        <th>Alumnos</th>
                    </tr>
                </thead>
                <tbody>
                    {visible.map((c) => (
                        <tr key={c.title}>
                            <td>{c.title}</td>
                            <td>{c.level}</td>
                            <td>{c.numStudents}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}
