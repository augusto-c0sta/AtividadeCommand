package receiver;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {
    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa adicionada: " + tarefa.getDescricao());
    }

    public Tarefa removerUltimaTarefa() {
        if (tarefas.isEmpty()) return null;

        Tarefa t = tarefas.remove(tarefas.size() - 1);
        System.out.println("Tarefa removida: " + t.getDescricao());
        return t;
    }

    public void restaurarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa restaurada: " + tarefa.getDescricao());
    }

    public Tarefa buscarPorDescricao(String descricao) {
        for (Tarefa t : tarefas) {
            if (t.getDescricao().equals(descricao)) {
                return t;
            }
        }
        return null;
    }

    public void concluirTarefa(String descricao) {
        Tarefa t = buscarPorDescricao(descricao);
        if (t != null) {
            t.setConcluida(true);
            System.out.println("Tarefa concluída: " + descricao);
        }
    }

    public void desfazerConclusao(String descricao) {
        Tarefa t = buscarPorDescricao(descricao);
        if (t != null) {
            t.setConcluida(false);
            System.out.println("Tarefa voltou para pendente: " + descricao);
        }
    }

    public void listarTarefas() {
        System.out.println("\nLista de tarefas:");
        for (Tarefa t : tarefas) {
            System.out.println("- " + t);
        }
    }
}