package factory;

import perfil.Ecologico;
import perfil.Economico;
import perfil.Perfil;
import perfil.Rapido;

public final class PerfilFactory {

    private PerfilFactory() {
    }

    public static Perfil criar(String codigo) {

        return switch (codigo) {
            case "ECONOMICO" -> new Economico();
            case "RAPIDO" -> new Rapido();
            case "ECOLOGICO" -> new Ecologico();
            default -> null;
        };
    }
}

/* extensibilidade

package factory;

import java.util.HashMap;
import java.util.Map;

import perfil.Ecologico;
import perfil.Economico;
import perfil.Perfil;
import perfil.Rapido;

public final class PerfilFactory {

    private static final Map<String, Perfil> PERFIS =
            new HashMap<>();

    static {

        PERFIS.put("ECONOMICO", new Economico());
        PERFIS.put("RAPIDO", new Rapido());
        PERFIS.put("ECOLOGICO", new Ecologico());
    }

    private PerfilFactory() {
    }

    public static Perfil criar(String codigo) {
        return PERFIS.get(codigo);
    }

}
*/