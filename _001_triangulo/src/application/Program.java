package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Triangulo;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner leitura = new Scanner(System.in);

		Triangulo x = new Triangulo();
		Triangulo y = new Triangulo();
		
		System.out.println("Digite as medidas do triângulo X:");
		System.out.print("a = ");
		x.a = leitura.nextDouble();
		System.out.print("b = ");
		x.b = leitura.nextDouble();
		System.out.print("c = ");
		x.c = leitura.nextDouble();
		
		System.out.println("\nDigite as medidas do triângulo Y:");
		System.out.print("a = ");
		y.a = leitura.nextDouble();
		System.out.print("b = ");
		y.b = leitura.nextDouble();
		System.out.print("c = ");
		y.c = leitura.nextDouble();
		
		double areax = x.area();
		double areay = y.area();
		
		System.out.println(String.format("\nÁrea do Triângulo X: %.4f", areax));
		System.out.println(String.format("Área do Triângulo Y: %.4f", areay));
		
		String maior = (areax > areay) ? "X" : "Y";
		System.out.println("\nMaior área: " + maior);
		
		leitura.close();
	}

}
