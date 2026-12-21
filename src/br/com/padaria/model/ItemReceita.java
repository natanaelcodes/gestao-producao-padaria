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
    public void alterarQuantidadeNecessaria(BigDecimal novaQuantidade) {
        if (novaQuantidade == null || novaQuantidade.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("A quantidade necessária deve ser maior que zero.");
        }
        this.quantidadeNecessaria = novaQuantidade;
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public BigDecimal getQuantidadeNecessaria() {
        return quantidadeNecessaria;
    }





}
