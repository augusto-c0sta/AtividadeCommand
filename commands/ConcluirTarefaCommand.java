package commands;

import command.Command;
import receiver.GerenciadorTarefas;

public class ConcluirTarefaCommand implements Command {

    private GerenciadorTarefas gerenciador;
    private String descricao;

    public ConcluirTarefaCommand(GerenciadorTarefas g, String descricao) {
        this.gerenciador = g;
        this.descricao = descricao;
    }

    public void execute() {
        gerenciador.concluirTarefa(descricao);
    }

    public void undo() {
        gerenciador.desfazerConclusao(descricao);
    }
}