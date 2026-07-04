package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Produto;

public class Program {

	public static void main(String[] args) {
	
		Locale.setDefault(Locale.US);		
		Scanner sc = new Scanner(System.in);
		
		var produto = new Produto();
		
		System.out.println("Digite os dados do produto: ");
		System.out.print("Nome: ");
		produto.nome = sc.nextLine();
		System.out.print("Preço: ");
		produto.preco = sc.nextDouble();
		System.out.print("Quantidade em estoque: ");
		produto.quantidade = sc.nextInt();
		
		System.out.println("\nDADOS DO PRODUTO: \n" + produto);
		
		System.out.print("\nQuantidade de produtos a ser adicionada no estoque: ");
		int quantidade = sc.nextInt();
		produto.adicionarProdutos(quantidade);
		
		System.out.println("\nDADOS ATUALIZADOS: \n" + produto);
		
		System.out.print("\nQuantidade de produtos a ser removida no estoque: ");
		quantidade = sc.nextInt();
		produto.removerProdutos(quantidade);
		
		System.out.println("\nDADOS ATUALIZADOS: \n" + produto);
		
		sc.close();
	}

}
