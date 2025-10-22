import Model.Pessoa;
import Model.TipoTarefa;


public class Main {
    public static void main(String[] args) {
        System.out.println(" Iniciando testes da Central de Tarefas...\n");

        // Criando pessoas
        Pessoa paulo = new Pessoa("Paulo", "Professor");
        Pessoa lourdes = new Pessoa("Lourdes", "Gerente");
        Pessoa carla = new Pessoa("Carla", "Analista");

        // Criando tarefas
        Tarefa tarefa1 = new Tarefa("Corrigir provas", TipoTarefa.URGENTE, paulo, 9);
        Tarefa tarefa2 = new Tarefa("Organizar reunião", TipoTarefa.NORMAL, 6);
        Tarefa tarefa3 = new Tarefa("Atualizar sistema", TipoTarefa.SUPORTE, 5);
        Tarefa tarefa4 = new Tarefa("Enviar e-mails", TipoTarefa.ROTINA, 3);
        Tarefa tarefa5 = new Tarefa("Planejar evento", TipoTarefa.URGENTE, 10);

        // Instanciando a central
        CentralDeTarefas central = new CentralDeTarefas();

        // Adicionando tarefas
        System.out.println(" Adicionando tarefas...");
        central.adicionarTarefa(tarefa1);
        central.adicionarTarefa(tarefa2);
        central.adicionarTarefa(tarefa3);
        central.adicionarTarefa(tarefa4);
        central.adicionarTarefa(tarefa5);

        // Listando tarefas sem responsável
//        System.out.println("\n Tarefas SEM responsável:");
//        for (Tarefa t : central.listarSemResponsavel()) {
//            System.out.println(t);
//        }

//        // Delegando tarefa
//        System.out.println("\n Delegando responsável para tarefa2:");
//        central.delegaTarefa(tarefa2, lourdes);
//
//        // Delegando outra tarefa
//        System.out.println("\n Delegando responsável para tarefa3:");
//        central.delegaTarefa(tarefa3, carla);
//
//        // Modificando tarefa
//        System.out.println("\n️ Modificando tarefa3:");
//        central.modificaTarefa(tarefa3, "Atualizar sistema de segurança e firewall", 8);
//
//        // Excluindo tarefa
//        System.out.println("\n🗑 Excluindo tarefa4:");
//        central.excluiTarefa(tarefa4);

        // Listando todas as tarefas
        System.out.println("\n Todas as tarefas restantes:");
        for (Tarefa t : central.listarTarefas()) {
            System.out.println(t);
        }

        //Executa tarefa
        central.executaTarefa(tarefa1);


        System.out.println("\n Todas as tarefas restantes:");
        for (Tarefa t : central.listarTarefas()) {
            System.out.println(t);
        }

        // Listando tarefas por prioridade
        System.out.println("\n Tarefas com prioridade >= 8:");
        for (Tarefa t : central.listarPorPrioridade(8)) {
            System.out.println(t);
        }

        System.out.println("\nListando tarefas sem responsável novamente");
        System.out.println(central.listarSemResponsavel());

    }
}