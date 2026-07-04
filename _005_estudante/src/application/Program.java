package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Estudante;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		var estudante = new Estudante();
		
		System.out.print("Digite o nome do aluno: ");
		estudante.nome = sc.nextLine();
		
		System.out.print("Digite a primeira nota: ");
		estudante.nota1 = sc.nextDouble();
		
		System.out.print("Digite a segunda nota: ");
		estudante.nota2 = sc.nextDouble();
		
		System.out.print("Digite a terceira nota: ");
		estudante.nota3 = sc.nextDouble();
		
		System.out.println("\nNome do Aluno: " + estudante.nome.toUpperCase());
		
		double notaFinal = estudante.notaFinal();
		System.out.println(String.format("Nota Final = %.2f", notaFinal));
		
		System.out.print("Situação do Aluno: ");
		if (notaFinal >= 60) {
			System.out.println("APROVADO");
		} else {
			System.out.println("REPROVADO");
			System.out.println(String.format("Pontos em falta para ser aprovado: %.2f", estudante.pontosFalta()));
		}
		
		sc.close();
	}

}
