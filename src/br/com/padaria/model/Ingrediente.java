package src.br.com.padaria.model;

import src.br.com.padaria.enums.UnidadeMedida;

import java.math.BigDecimal;

public class Ingrediente {
    private String codigo;
    private String nome;
    private UnidadeMedida unidadeMedida;
    private BigDecimal estoqueMinimo;

    public Ingrediente(String codigo, String nome, UnidadeMedida unidadeMedida, BigDecimal estoqueMinimo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código do ingrediente é obrigatório.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do ingrediente é obrigatório.");
        }
        if (unidadeMedida == null) {
            throw new IllegalArgumentException("Unidade de medida é obrigatória.");
        }
        if (estoqueMinimo == null || estoqueMinimo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Estoque mínimo não pode ser nulo ou negativo.");
        }
validarEstoqueMinimo(estoqueMinimo);
        this.codigo = codigo;
        this.nome = nome;
        this.unidadeMedida = unidadeMedida;
        this.estoqueMinimo = estoqueMinimo;
    }
    public void alterarEstoqueMinimo(BigDecimal novoEstoqueminimo){
        if (novoEstoqueminimo == null || novoEstoqueminimo.compareTo(BigDecimal.ZERO) <=0){
            throw new IllegalArgumentException("Valor do novo estoque Inválido!");
        }
        this.estoqueMinimo = novoEstoqueminimo;
    }
    private void validarEstoqueMinimo(BigDecimal estoqueMinimo) {
        if (estoqueMinimo == null || estoqueMinimo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Estoque mínimo não pode ser nulo ou negativo.");
        }
    }
    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public UnidadeMedida getUnidadeMedida() {
        return unidadeMedida;
    }

    public BigDecimal getEstoqueMinimo() {
        return estoqueMinimo;
    }
}

