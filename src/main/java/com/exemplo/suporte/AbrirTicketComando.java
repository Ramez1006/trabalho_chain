package com.exemplo.suporte;

/** Concrete Command — encapsula a ação "abrir ticket". */
public class AbrirTicketComando implements Comando {

    private final CentralSuporte central;
    private final Ticket ticket;

    public AbrirTicketComando(CentralSuporte central, Ticket ticket) {
        this.central = central;
        this.ticket = ticket;
    }

    @Override public void executar() { central.abrir(ticket); }
    @Override public void desfazer() { central.remover(ticket); }
    @Override public String descricao() { return "Abrir " + ticket; }
}
