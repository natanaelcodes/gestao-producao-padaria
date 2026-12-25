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
    public void adicionar(ItemReceita itemReceita){


        itemReceitas.add(itemReceita);
    }
    private boolean existeIngrediente(String codigo){
        for (ItemReceita i : itemReceitas){
            if (i.getIngrediente().getCodigo().equals(codigo)){
                return true;
            }
        }
        return false;
    }
    private void validarIngredientesUnicos(List<ItemReceita> itens) {
        Set<String> codigosIngredientes = new HashSet<>();

        for (ItemReceita item : itens) {
            String codigo = item.getIngrediente().getCodigo();

            if (!codigosIngredientes.add(codigo)) {
                throw new IllegalArgumentException(
                        "A receita não pode possuir o mesmo ingrediente mais de uma vez.");
            }
        }
    }
    public Map<Ingrediente , BigDecimal> calcularQuantidadesParaRendimento(BigDecimal quantidadeDesejada){
        Map<Ingrediente , BigDecimal> quantidadesCalculadas= new HashMap<>();
        BigDecimal fatorEscala = quantidadeDesejada.divide(BigDecimal.valueOf(this.rendimento), 4, RoundingMode.HALF_UP);
        BigDecimal novoValorIgrediente;
        for(ItemReceita i : itemReceitas){
            novoValorIgrediente = i.getQuantidadeNecessaria().multiply(fatorEscala).setScale(3, RoundingMode.HALF_UP);
            quantidadesCalculadas.put(i.getIngrediente() , novoValorIgrediente);


        }
        return quantidadesCalculadas;
    }

}
