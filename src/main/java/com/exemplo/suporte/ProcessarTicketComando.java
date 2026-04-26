package com.exemplo.suporte;

/**
 * Concrete Command que dispara a Chain of Responsibility.
 * Aqui os dois padrões se conectam: o Invoker manda executar
 * este Command, que entrega o ticket ao primeiro handler da cadeia.
 */
public class ProcessarTicketComando implements Comando {

    private final Atendente cadeia;
    private final Ticket ticket;

    public ProcessarTicketComando(Atendente cadeia, Ticket ticket) {
        this.cadeia = cadeia;
        this.ticket = ticket;
    }

    @Override
    public void executar() {
        System.out.println("\n>>> Processando " + ticket);
        cadeia.tratar(ticket);
    }

    @Override
    public void desfazer() {
        // Em um cenário real, poderíamos reverter atribuições.
        System.out.println("[Undo] Processamento do ticket #" + ticket.getId() + " revertido.");
        ticket.resolver(null, null);
    }

    @Override
    public String descricao() {
        return "Processar ticket #" + ticket.getId();
    }
}
