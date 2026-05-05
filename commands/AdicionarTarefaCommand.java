package commands;

import command.Command;
import receiver.GerenciadorTarefas;
import receiver.Tarefa;

public class AdicionarTarefaCommand implements Command {

    private GerenciadorTarefas gerenciador;
    private Tarefa tarefa;

    public AdicionarTarefaCommand(GerenciadorTarefas g, String descricao) {
        this.gerenciador = g;
        this.tarefa = new Tarefa(descricao);
    }

    public void execute() {
        gerenciador.adicionarTarefa(tarefa);
    }

    public void undo() {
        gerenciador.removerUltimaTarefa();
    }
}