package src.br.com.padaria.model;

import java.math.BigDecimal;

public class ItemReceita {
    private Ingrediente ingrediente;
    private BigDecimal quantidadeNecessaria;

    public ItemReceita(Ingrediente ingrediente, BigDecimal quantidadeNecessaria) {
        if (ingrediente == null) {
            throw new IllegalArgumentException("O ingrediente é obrigatório.");
        }
        validarQuantidade(quantidadeNecessaria);

        this.ingrediente = ingrediente;
        this.quantidadeNecessaria = quantidadeNecessaria;
    }

    public void alterarQuantidadeNecessaria(BigDecimal novaQuantidade) {
        validarQuantidade(novaQuantidade);
        this.quantidadeNecessaria = novaQuantidade;
    }

    private void validarQuantidade(BigDecimal quantidade) {
        if (quantidade == null || quantidade.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("A quantidade necessária deve ser maior que zero.");
        }
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public BigDecimal getQuantidadeNecessaria() {
        return quantidadeNecessaria;
    }
}
