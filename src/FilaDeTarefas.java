import java.util.*;

public class FilaDeTarefas {
    private Queue<Tarefa> fila = new LinkedList<>();

    public void adicionarTarefa(Tarefa tarefa) {
        fila.add(tarefa);
    }

    public boolean removerTarefa(Tarefa tarefa) {
        return fila.remove(tarefa);
    }

    public List<Tarefa> listarTarefas() {
        return new ArrayList<>(fila);
    }
}