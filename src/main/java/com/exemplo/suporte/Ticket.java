package com.exemplo.suporte;

/**
 * Representa um ticket de suporte aberto por um cliente.
 * É a "requisição" que percorre a Chain of Responsibility e
 * que também é encapsulada pelos Commands.
 */
public class Ticket {

    public enum Prioridade { BAIXA, MEDIA, ALTA, CRITICA }
    public enum Categoria { FINANCEIRO, TECNICO, COMERCIAL, JURIDICO }

    private final int id;
    private final String descricao;
    private final Categoria categoria;
    private final Prioridade prioridade;
    private final boolean clientePremium;
    private String resolucao;
    private String resolvidoPor;

    public Ticket(int id, String descricao, Categoria categoria,
                  Prioridade prioridade, boolean clientePremium) {
        this.id = id;
        this.descricao = descricao;
        this.categoria = categoria;
        this.prioridade = prioridade;
        this.clientePremium = clientePremium;
    }

    public int getId() { return id; }
    public String getDescricao() { return descricao; }
    public Categoria getCategoria() { return categoria; }
    public Prioridade getPrioridade() { return prioridade; }
    public boolean isClientePremium() { return clientePremium; }
    public String getResolucao() { return resolucao; }
    public String getResolvidoPor() { return resolvidoPor; }

    public void resolver(String resolvidoPor, String resolucao) {
        this.resolvidoPor = resolvidoPor;
        this.resolucao = resolucao;
    }

    @Override
    public String toString() {
        return String.format("Ticket #%d [%s/%s] premium=%s -> %s",
                id, categoria, prioridade, clientePremium, descricao);
    }
}
