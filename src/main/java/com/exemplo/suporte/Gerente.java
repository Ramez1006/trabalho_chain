package com.exemplo.suporte;

/** Handler concreto — Gerente (último recurso para casos críticos). */
public class Gerente extends Atendente {

    public Gerente() { super("GERENTE"); }

    @Override
    protected boolean podeTratar(Ticket t) {
        return t.getPrioridade() == Ticket.Prioridade.CRITICA
                || t.isClientePremium();
    }

    @Override
    protected void resolver(Ticket t) {
        t.resolver(nome, "Atendimento prioritário pela gerência.");
        System.out.println("[GERENTE] Resolveu ticket #" + t.getId());
    }
}
