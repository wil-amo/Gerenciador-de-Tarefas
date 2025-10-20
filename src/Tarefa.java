import Model.Pessoa;
import Model.TipoTarefa;

public class Tarefa   {
    private String descricao;
    private TipoTarefa tipo;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public TipoTarefa getTipo() {
        return tipo;
    }

    public void setTipo(TipoTarefa tipo) {
        this.tipo = tipo;
    }

    public Pessoa getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Pessoa responsavel) {
        this.responsavel = responsavel;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }

    private Pessoa responsavel;

    public Tarefa(String descricao, TipoTarefa tipo, Pessoa responsavel, int prioridade) {
        this.descricao = descricao;
        this.tipo = tipo;
        this.responsavel = responsavel;
        this.prioridade = prioridade;
    }

    public Tarefa(String descricao, TipoTarefa tipo, int prioridade) {
        this(descricao, tipo, null, prioridade);
    }




    @Override
    public String toString() {
        return "Tarefa{" +
                "descricao='" + descricao + '\'' +
                ", tipo=" + tipo +
                ", responsavel=" + (responsavel != null ? responsavel.getNome() : "Sem responsável") +
                ", prioridade=" + prioridade +
                '}';
    }



    public boolean temResponsavel() {
        return responsavel != null;
    }


    public void atribuirResponsavel(Pessoa pessoa) {
        this.responsavel = pessoa;
    }
    private int prioridade;


    }

