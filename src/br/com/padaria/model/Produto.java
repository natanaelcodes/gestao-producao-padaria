package src.br.com.padaria.model;

import java.util.ArrayList;
import java.util.List;

public class Produto {
private Integer id;
private String nome;
private Integer rendimentoPorReceita;
private List<ItemReceita> itensReceita= new ArrayList<>();

    public Produto(Integer id, String nome, Integer rendimentoPorReceita) {
        this.id = id;
        this.nome = nome;
        this.rendimentoPorReceita = rendimentoPorReceita;
    }

}
