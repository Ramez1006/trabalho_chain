package com.exemplo.suporte;

/**
 * Demonstração: Command + Chain of Responsibility juntos.
 *
 *  - O Invoker recebe Commands (abrir, processar, fechar).
 *  - O Command "Processar" delega para uma cadeia de Atendentes
 *    (N1 -> N2 -> Financeiro -> Gerente), cada um decidindo se
 *    trata ou repassa.
 *  - O Invoker mantém histórico, permitindo undo.
 */
public class Main {

    public static void main(String[] args) {
        // Receiver
        CentralSuporte central = new CentralSuporte();

        // Monta a cadeia (Chain of Responsibility)
        Atendente n1 = new AtendenteN1();
        Atendente n2 = new AtendenteN2();
        Atendente fin = new AtendenteFinanceiro();
        Atendente ger = new Gerente();
        n1.encadear(n2).encadear(fin).encadear(ger);

        // Invoker do Command
        Invoker invoker = new Invoker();

        // Tickets de exemplo
        Ticket t1 = new Ticket(1, "Não consigo logar",
                Ticket.Categoria.TECNICO, Ticket.Prioridade.BAIXA, false);
        Ticket t2 = new Ticket(2, "Cobrança duplicada",
                Ticket.Categoria.FINANCEIRO, Ticket.Prioridade.MEDIA, false);
        Ticket t3 = new Ticket(3, "Servidor fora do ar",
                Ticket.Categoria.TECNICO, Ticket.Prioridade.CRITICA, true);

        // Sequência de comandos
        invoker.executar(new AbrirTicketComando(central, t1));
        invoker.executar(new AbrirTicketComando(central, t2));
        invoker.executar(new AbrirTicketComando(central, t3));

        invoker.executar(new ProcessarTicketComando(n1, t1));
        invoker.executar(new ProcessarTicketComando(n1, t2));
        invoker.executar(new ProcessarTicketComando(n1, t3));

        invoker.executar(new FecharTicketComando(central, t1));

        // Desfaz o último comando (reabre o ticket #1)
        invoker.desfazerUltimo();

        System.out.println("\n--- RESULTADO FINAL ---");
        System.out.println(t1 + " | resolvido por: " + t1.getResolvidoPor());
        System.out.println(t2 + " | resolvido por: " + t2.getResolvidoPor());
        System.out.println(t3 + " | resolvido por: " + t3.getResolvidoPor());
    }
}
