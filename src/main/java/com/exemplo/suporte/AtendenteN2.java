package com.exemplo.suporte;

/** Handler concreto — Suporte N2 (técnico mais complexo). */
public class AtendenteN2 extends Atendente {

    public AtendenteN2() { super("N2"); }

    @Override
    protected boolean podeTratar(Ticket t) {
        return t.getCategoria() == Ticket.Categoria.TECNICO
                && (t.getPrioridade() == Ticket.Prioridade.MEDIA
                 || t.getPrioridade() == Ticket.Prioridade.ALTA);
    }

    @Override
    protected void resolver(Ticket t) {
        t.resolver(nome, "Diagnóstico avançado realizado pelo time N2.");
        System.out.println("[N2] Resolveu ticket #" + t.getId());
    }
}
