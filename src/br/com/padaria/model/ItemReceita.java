package src.br.com.padaria.model;


import java.math.BigDecimal;
import java.util.Objects;

public class ItemReceita {
private Ingrediente ingrediente;
private BigDecimal quantidadeNecessaria;

    public ItemReceita(Ingrediente ingrediente, BigDecimal quantidadeNecessaria) {
        this.ingrediente = ingrediente;
        this.quantidadeNecessaria = quantidadeNecessaria;
    }
public BigDecimal adicionarIgrediente(){
   BigDecimal quantidadeFinal = ingrediente.getEstoqueAtual().subtract(quantidadeNecessaria);
   return quantidadeFinal;
}
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ItemReceita that)) return false;
        return Objects.equals(ingrediente, that.ingrediente);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(ingrediente);
    }
}
