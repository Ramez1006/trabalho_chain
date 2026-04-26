package com.exemplo.suporte;

/**
 * Command Pattern — interface comum para todos os comandos.
 * Cada ação do sistema (abrir, escalar, fechar ticket, etc.)
 * é encapsulada como um objeto que sabe se executar e se desfazer.
 */
public interface Comando {
    void executar();
    void desfazer();
    String descricao();
}
