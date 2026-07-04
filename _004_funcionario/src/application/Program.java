package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Funcionario;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		var funcionario = new Funcionario();
		
		System.out.print("Nome: ");
		funcionario.nome = sc.nextLine();
		
		System.out.print("Salário bruto: $ ");
		funcionario.salarioBruto = sc.nextDouble();
		
		System.out.print("Imposto: $ ");
		funcionario.imposto = sc.nextDouble();
		
		System.out.println("\nDados do funcionário:\n" + funcionario);
		
		System.out.print("\nQual a percentagem de aumento de salário? ");
		double percentagem = sc.nextDouble();
		funcionario.aumentarSalario(percentagem);
		
		System.out.println("\nDados atualizados:\n" + funcionario);
		
		sc.close();
	}

}
