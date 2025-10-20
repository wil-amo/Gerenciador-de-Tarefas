import java.util.*;

public class PilhaDeTarefas {
    private Deque<Tarefa> pilha = new ArrayDeque<>();

    public void adicionarTarefa(Tarefa tarefa) {
        pilha.push(tarefa);
    }

    public boolean removerTarefa(Tarefa tarefa) {
        return pilha.remove(tarefa);
    }

    public List<Tarefa> listarTarefas() {
        return new ArrayList<>(pilha);
    }
}