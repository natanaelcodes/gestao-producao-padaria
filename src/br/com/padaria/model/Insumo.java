package src.br.com.padaria.model;

import src.br.com.padaria.enums.UnidadeMedida;

import java.math.BigDecimal;

public class Insumo {
private String codigo;
private String nome;
private UnidadeMedida unidadedeMedida;
private BigDecimal estoqueAtual;

    public Insumo(String codigo, String nome, UnidadeMedida unidadedeMedida) {
        this.codigo = codigo;
        this.nome = nome;
        this.unidadedeMedida = unidadedeMedida;

    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public UnidadeMedida getUnidadedeMedida() {
        return unidadedeMedida;
    }
}


