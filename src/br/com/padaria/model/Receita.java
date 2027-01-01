package br.com.padaria.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Receita {
    private String id;
    private String nome;
    private List<ItemReceita> itemReceitas;
    private BigDecimal rendimento;

    public Receita(String id , String nome, List<ItemReceita> itemReceitas, BigDecimal rendimento) {
        if(itemReceitas == null || itemReceitas.isEmpty()){
            throw new IllegalArgumentException("A lista de Ingredientes não pode estar vazia!");
        }
        if (nome == null || nome.isBlank() || id == null || id.isBlank()){
            throw new IllegalArgumentException("Valores inválidos!");
        }
        if (rendimento == null || rendimento.compareTo(BigDecimal.ZERO) <= 0) {
throw new IllegalArgumentException("Valor de rendimento inválido!");
        }
        this.itemReceitas = new ArrayList<>(itemReceitas);
validarIngredientesUnicos(this.itemReceitas);

        this.id = id;
        this.nome = nome;
        this.rendimento = rendimento;
    }
    public void adicionar(ItemReceita itemReceita){

if(itemReceita == null || existeIngrediente(itemReceita.getIngrediente().getCodigo())){
    throw new IllegalArgumentException("Não é possivel realizar essa operação!");
}
        itemReceitas.add(itemReceita);
    }
    public void remover(String codigoIngrediente){
        ItemReceita itemEncontrado = null;
        if (codigoIngrediente == null || codigoIngrediente.isBlank() || itemReceitas.isEmpty()) {
            throw new IllegalArgumentException("Não é possivel remover esse Ingrediente!");
        }


for (ItemReceita item : itemReceitas){
    if(item.getIngrediente().getCodigo().equals(codigoIngrediente)){
        itemEncontrado = item;
        break;
    }
}
        if (itemEncontrado == null){
            throw new IllegalArgumentException("Ingrediente não encontrado na receita!");
        }
if (itemReceitas.size() == 1){
    throw new IllegalStateException("A lista não pode ser vazia!");
}

itemReceitas.remove(itemEncontrado);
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
        BigDecimal fatorEscala = quantidadeDesejada.divide(rendimento);
        BigDecimal novoValorIgrediente;
        for(ItemReceita i : itemReceitas){
            novoValorIgrediente = i.getQuantidadeNecessaria().multiply(fatorEscala).setScale(3, RoundingMode.HALF_UP);
            quantidadesCalculadas.put(i.getIngrediente() , novoValorIgrediente);


        }
        return quantidadesCalculadas;
    }

}
