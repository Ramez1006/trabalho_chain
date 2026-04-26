package com.exemplo.suporte;

/** Handler concreto — Suporte N1 (problemas simples). */
public class AtendenteN1 extends Atendente {

    public AtendenteN1() { super("N1"); }

    @Override
    protected boolean podeTratar(Ticket t) {
        return t.getPrioridade() == Ticket.Prioridade.BAIXA
                && t.getCategoria() == Ticket.Categoria.TECNICO;
    }

    @Override
    protected void resolver(Ticket t) {
        t.resolver(nome, "Solução padrão aplicada (FAQ).");
        System.out.println("[N1] Resolveu ticket #" + t.getId());
    }
}
