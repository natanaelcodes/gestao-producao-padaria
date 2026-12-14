package src.br.com.padaria.model;

import src.br.com.padaria.enums.UnidadeMedida;
import src.br.com.padaria.exception.EstoqueInsuficienteException;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Ingrediente {
private String codigo;
private String nome;
private UnidadeMedida unidadedeMedida;
private BigDecimal estoqueAtual;
private BigDecimal estoqueMinimo;

    public Ingrediente(String codigo, String nome, UnidadeMedida unidadedeMedida , BigDecimal estoqueAtual , BigDecimal estoqueMinimo) {
this.codigo = codigo;
        this.nome = nome;
        this.estoqueAtual = estoqueAtual;
        this.estoqueMinimo = estoqueMinimo;
validarEstoque(estoqueAtual , estoqueMinimo);
    }
    private void validarEstoque(BigDecimal estoqueAtual , BigDecimal estoqueMinimo) {
        if (estoqueAtual == null || estoqueMinimo == null) {
            throw new EstoqueInsuficienteException("Estoque atual e mínimo não podem ser nulos.");
        }

        if (estoqueAtual.compareTo(estoqueMinimo) < 0) {
            throw new EstoqueInsuficienteException(
                    "Estoque insuficiente para " + nome + ". Atual: " + estoqueAtual + ", Mínimo: " + estoqueMinimo
            );
        }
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

    public BigDecimal getEstoqueAtual() {
        return estoqueAtual;
    }

    public BigDecimal getEstoqueMinimo() {
        return estoqueMinimo;
    }
}


