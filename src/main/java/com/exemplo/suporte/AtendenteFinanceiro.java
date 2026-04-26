package com.exemplo.suporte;

/** Handler concreto — Setor Financeiro. */
public class AtendenteFinanceiro extends Atendente {

    public AtendenteFinanceiro() { super("FINANCEIRO"); }

    @Override
    protected boolean podeTratar(Ticket t) {
        return t.getCategoria() == Ticket.Categoria.FINANCEIRO;
    }

    @Override
    protected void resolver(Ticket t) {
        t.resolver(nome, "Cobrança/estorno tratado pelo financeiro.");
        System.out.println("[FINANCEIRO] Resolveu ticket #" + t.getId());
    }
}
