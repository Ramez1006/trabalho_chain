package com.exemplo.suporte;

import java.util.ArrayList;
import java.util.List;

/**
 * Receiver dos Commands — concentra a lógica real de negócio
 * sobre tickets. Os Commands apenas chamam métodos daqui.
 */
public class CentralSuporte {

    private final List<Ticket> abertos = new ArrayList<>();
    private final List<Ticket> fechados = new ArrayList<>();

    public void abrir(Ticket t) {
        abertos.add(t);
        System.out.println("[Central] Ticket aberto: " + t);
    }

    public void remover(Ticket t) {
        abertos.remove(t);
        System.out.println("[Central] Ticket removido: #" + t.getId());
    }

    public void fechar(Ticket t) {
        abertos.remove(t);
        fechados.add(t);
        System.out.println("[Central] Ticket fechado: #" + t.getId());
    }

    public void reabrir(Ticket t) {
        fechados.remove(t);
        abertos.add(t);
        System.out.println("[Central] Ticket reaberto: #" + t.getId());
    }

    public List<Ticket> getAbertos() { return abertos; }
}
