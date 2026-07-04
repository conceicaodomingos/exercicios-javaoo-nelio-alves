/*
 * Fazer um programa para ler os dados de um produto em estoque (nome, preço, e quantidade em estoque). Em
 * seguida:
 * - Mostrar os dados do produto (nome, preço, quantidade em estoque, valor total no estoque).
 * - Realizar uma entrada no estoque e mostrar novamente os dados do produto.
 * - Realizar uma saída no estoque e mostrar novamente os dados do produto.
 */

package entities;

public class Produto {

	public String nome;
	public double preco;
	public int quantidade;
	
	public double valorTotalEstoque() {
		return preco * quantidade;
	}
	
	public void adicionarProdutos(int quantidade) {
		this.quantidade += quantidade;
	}
	
	public void removerProdutos(int quantidade) {
		this.quantidade -= quantidade;
	}

	@Override
	public String toString() {
		return "[Nome = " + nome 
				+ ", Preço = $ " + String.format("%.2f", preco) 
				+ ", Quantidade = " + quantidade 
				+ ", Valor Total em Estoque = $ " 
				+ String.format("%.2f", valorTotalEstoque()) + "]";
	}
}
