package app;

import receiver.GerenciadorTarefas;
import invoker.PainelControle;
import commands.*;

public class Main {
    public static void main(String[] args) {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        PainelControle painel = new PainelControle();

        // etapa 1
        painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Estudar Command"));
        painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Implementar exercício"));
        painel.executarComando(new ConcluirTarefaCommand(gerenciador, "Estudar Command"));

        // etapa 2
        painel.desfazerUltimoComando();

        // etapa 3
        painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Revisar Observer"));
        painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Estudar Chain of Responsibility"));
        painel.adicionarNaFila(new ConcluirTarefaCommand(gerenciador, "Implementar exercício"));

        painel.processarFila();

        // etapa 4
        gerenciador.listarTarefas();
    }
}