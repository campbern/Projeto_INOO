package factory;

import modal.Aereo;
import modal.Aquaviario;
import modal.Modal;
import modal.Rodoviario;

public final class ModalFactory {

    private ModalFactory() {
    }

    public static Modal criar(String codigo) {

        return switch (codigo) {
            case "RODOVIARIO" -> new Rodoviario();
            case "AEREO" -> new Aereo();
            case "AQUAVIARIO" -> new Aquaviario();
            default -> null;
        };
    }
}

/* extensibilidade

package factory;

import java.util.HashMap;
import java.util.Map;

import modal.Aereo;
import modal.Aquaviario;
import modal.Modal;
import modal.Rodoviario;

public final class ModalFactory {

    private static final Map<String, Modal> MODAIS =
            new HashMap<>();

    static {

        MODAIS.put("RODOVIARIO", new Rodoviario());
        MODAIS.put("AEREO", new Aereo());
        MODAIS.put("AQUAVIARIO", new Aquaviario());
    }

    private ModalFactory() {
    }

    public static Modal criar(String codigo) {
        return MODAIS.get(codigo);
    }

}
*/