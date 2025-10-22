import Model.Pessoa;
import Model.TipoTarefa;

import java.util.*;

public class CentralDeTarefas implements IGerenciaTarefas {
    private FilaDeTarefas fila = new FilaDeTarefas();
    private PilhaDeTarefas pilha = new PilhaDeTarefas();

    @Override
    public void adicionarTarefa(Tarefa tarefa) {
        if (tarefa.getTipo() == TipoTarefa.URGENTE && tarefa.getPrioridade() >= 8) {
            pilha.adicionarTarefa(tarefa);
            System.out.println("Tarefa urgente adicionada à PILHA.");
        } else {
            fila.adicionarTarefa(tarefa);
            System.out.println("Tarefa comum adicionada à FILA.");
        }
    }

    public void delegaTarefa(Tarefa tarefa, Pessoa novoResponsavel) {
        if (tarefa.temResponsavel()) {
            System.out.println("Tarefa já tinha responsável: " + tarefa.getResponsavel().getNome());
            System.out.println("Trocando para: " + novoResponsavel.getNome());
        } else {
            System.out.println("Atribuindo responsável: " + novoResponsavel.getNome());
        }

        tarefa.atribuirResponsavel(novoResponsavel);
    }

    public void executaTarefa(Tarefa tarefa) {
        boolean removida = pilha.removerTarefa(tarefa) || fila.removerTarefa(tarefa);

        if (removida) {
            System.out.println("A Tarefa: {\n" + tarefa + "}\nfoi executada com sucesso");
        } else {
            System.out.println("A Tarefa não foi encontrada");
        }
    }


    @Override
    public void excluiTarefa(Tarefa tarefa) {
        boolean removida = false;

        if (tarefa.getPrioridade() <= 8) {
            removida = fila.removerTarefa(tarefa);
            if (removida) {
                System.out.println("Tarefa removida com sucesso da FILA");
            }
        } else {
            removida = pilha.removerTarefa(tarefa);
            if (removida) {
                System.out.println("Tarefa removida com sucesso da PILHA");
            }
        }

        if (!removida) {
            System.out.println("Tarefa não encontrada.");
        }
    }


    @Override
    public void modificaTarefa(Tarefa tarefa, String novaDescricao, int novaPrioridade) {
        tarefa.setDescricao(novaDescricao);
        tarefa.setPrioridade(novaPrioridade);
        System.out.println("Tarefa modificada com sucesso.");
    }

    @Override
    public List<Tarefa> listarTarefas() {
        List<Tarefa> todas = new ArrayList<>();
        todas.addAll(pilha.listarTarefas());
        todas.addAll(fila.listarTarefas());
        return todas;
    }

    @Override
    public List<Tarefa> listarSemResponsavel() {
        List<Tarefa> semResp = new ArrayList<>();
        for (Tarefa t : listarTarefas()) {
            if (!t.temResponsavel()) {
                semResp.add(t);
            }
        }
        return semResp;
    }

    @Override
    public List<Tarefa> listarPorPrioridade(int prioridadeMinima) {
        List<Tarefa> filtradas = new ArrayList<>();
        for (Tarefa t : listarTarefas()) {
            if (t.getPrioridade() >= prioridadeMinima) {
                filtradas.add(t);
            }
        }
        return filtradas;
    }
}