package com.exemplo.suporte;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Invoker do Command Pattern.
 * Mantém um histórico para suportar "desfazer" (undo).
 */
public class Invoker {

    private final Deque<Comando> historico = new ArrayDeque<>();

    public void executar(Comando c) {
        System.out.println("\n[Invoker] >> " + c.descricao());
        c.executar();
        historico.push(c);
    }

    public void desfazerUltimo() {
        if (historico.isEmpty()) {
            System.out.println("[Invoker] Nada para desfazer.");
            return;
        }
        Comando c = historico.pop();
        System.out.println("\n[Invoker] << UNDO: " + c.descricao());
        c.desfazer();
    }
}
