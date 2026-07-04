package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Retangulo;

public class Program {

	public static void main(String[] args) {
	
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		var retangulo = new Retangulo();
		
		System.out.print("Digite a largura do retângulo: ");
		retangulo.largura = sc.nextDouble();
		
		System.out.print("Digite a altura do triângulo: ");
		retangulo.altura = sc.nextDouble();
		
		System.out.println(String.format("\nÁREA = %.2f", retangulo.area()));
		System.out.println(String.format("PERIMETRO = %.2f", retangulo.perimetro()));
		System.out.println(String.format("DIAGONAL = %.2f", retangulo.diagonal()));
		
		sc.close();
	}
}
