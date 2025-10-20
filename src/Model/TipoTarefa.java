package Model;

public enum TipoTarefa {
    NORMAL(2),
    ROTINA(3),
    SUPORTE(5),
    URGENTE(8);

    private final int prioridadePadrao;

    TipoTarefa(int prioridadePadrao) {
        this.prioridadePadrao = prioridadePadrao;
    }

    public int getPrioridadePadrao() {
        return prioridadePadrao;
    }
}
