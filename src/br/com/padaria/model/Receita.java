package src.br.com.padaria.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Receita {
    private String id;
    private String nome;
    private List<ItemReceita> itemReceitas;
    private Integer rendimento;

    public Receita(String nome, List<ItemReceita> itemReceitas, Integer rendimento) {
        this.itemReceitas = new ArrayList<>(itemReceitas);
        validarIngredientesUnicos(this.itemReceitas);


        this.nome = nome;
        this.rendimento = rendimento;
    }

}
