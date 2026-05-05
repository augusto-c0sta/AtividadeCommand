package invoker;

import command.Command;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class PainelControle {

    private Stack<Command> historico = new Stack<>();
    private Queue<Command> fila = new LinkedList<>();

    public void executarComando(Command command) {
        command.execute();
        historico.push(command);
    }

    public void desfazerUltimoComando() {
        if (!historico.isEmpty()) {
            System.out.println("\nDesfazendo último comando...");
            Command cmd = historico.pop();
            cmd.undo();
        }
    }

    public void adicionarNaFila(Command command) {
        fila.add(command);
        System.out.println("Comando adicionado na fila.");
    }

    public void processarFila() {
        System.out.println("\nProcessando fila...");
        while (!fila.isEmpty()) {
            Command cmd = fila.poll();
            cmd.execute();
            historico.push(cmd);
        }
    }
}