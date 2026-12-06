package es.us.dp1.boletin.ej5;

import java.util.EnumMap;
import java.util.Map;

import org.jpatterns.gof.FlyweightPattern;

@FlyweightPattern.FlyweightFactory
public class FabricaTiposButaca {

    private final Map<CategoriaButaca, TipoButaca> tipos = new EnumMap<>(CategoriaButaca.class);

    public TipoButaca obtener(CategoriaButaca categoria) {
        return tipos.computeIfAbsent(categoria, TipoButaca::new);
    }

    public int tiposCreados() {
        return tipos.size();
    }
}
