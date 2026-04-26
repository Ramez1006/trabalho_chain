package com.exemplo.suporte;

/** Concrete Command — encapsula a ação "fechar ticket". */
public class FecharTicketComando implements Comando {

    private final CentralSuporte central;
    private final Ticket ticket;

    public FecharTicketComando(CentralSuporte central, Ticket ticket) {
        this.central = central;
        this.ticket = ticket;
    }

    @Override public void executar() { central.fechar(ticket); }
    @Override public void desfazer() { central.reabrir(ticket); }
    @Override public String descricao() { return "Fechar ticket #" + ticket.getId(); }
}
