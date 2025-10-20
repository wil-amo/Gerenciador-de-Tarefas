import Model.Pessoa;

import java.util.List;

public interface IGerenciaTarefas {
    void adicionarTarefa(Tarefa tarefa);
    void delegaTarefa(Tarefa tarefa, Pessoa novoResponsavel);
    void excluiTarefa(Tarefa tarefa);
    default void modificaTarefa(Tarefa tarefa, String novaDescricao, int novaPrioridade){};
    List<Tarefa> listarTarefas();
    List<Tarefa> listarSemResponsavel();
    List<Tarefa> listarPorPrioridade(int prioridadeMinima);
}

