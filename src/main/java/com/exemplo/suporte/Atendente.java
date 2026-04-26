package com.exemplo.suporte;

/**
 * Handler abstrato da Chain of Responsibility.
 * Cada nível de atendimento decide se trata o ticket
 * ou repassa para o próximo handler da cadeia.
 */
public abstract class Atendente {

    protected Atendente proximo;
    protected final String nome;

    protected Atendente(String nome) {
        this.nome = nome;
    }

    public Atendente encadear(Atendente proximo) {
        this.proximo = proximo;
        return proximo; // permite encadear de forma fluente
    }

    public final void tratar(Ticket t) {
        if (podeTratar(t)) {
            resolver(t);
        } else if (proximo != null) {
            System.out.println("[" + nome + "] não pode tratar — repassando.");
            proximo.tratar(t);
        } else {
            System.out.println("[!] Ticket #" + t.getId()
                    + " não pôde ser resolvido por ninguém na cadeia.");
        }
    }

    protected abstract boolean podeTratar(Ticket t);
    protected abstract void resolver(Ticket t);
}
