package commands;

import command.Command;
import receiver.GerenciadorTarefas;
import receiver.Tarefa;

public class RemoverUltimaTarefaCommand implements Command {

    private GerenciadorTarefas gerenciador;
    private Tarefa removida;

    public RemoverUltimaTarefaCommand(GerenciadorTarefas g) {
        this.gerenciador = g;
    }

    public void execute() {
        removida = gerenciador.removerUltimaTarefa();
    }

    public void undo() {
        if (removida != null) {
            gerenciador.restaurarTarefa(removida);
        }
    }
}