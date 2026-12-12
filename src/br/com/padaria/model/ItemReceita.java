package src.br.com.padaria.model;


import java.math.BigDecimal;
import java.util.Objects;

public class ItemReceita {
private Insumo insumo;
private BigDecimal quantidadeNecessaria;

    public ItemReceita(Insumo insumo, BigDecimal quantidadeNecessaria) {
        this.insumo = insumo;
        this.quantidadeNecessaria = quantidadeNecessaria;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ItemReceita that)) return false;
        return Objects.equals(insumo, that.insumo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(insumo);
    }
}
