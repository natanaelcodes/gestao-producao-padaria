package src.br.com.padaria.enums;

public enum StatusLote {
PlANEJADO(1) , EM_FERMENTACAO(2) , FORNO(3) , ENTREGUE(4);
private final int prioridade;
    StatusLote(int prioridade) {
        this.prioridade = prioridade;
    }

    public int getPrioridade() {
        return prioridade;
    }
}

