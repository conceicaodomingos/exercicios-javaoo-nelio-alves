package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Funcionario;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		var f1 = new Funcionario();
		var f2 = new Funcionario();
		
		System.out.println("Dados do primeiro funcionário: ");
		System.out.print("Nome: ");
		f1.nome = sc.next();
		System.out.printf("Valor por hora do(a) %s: $ ", f1.nome);
		f1.valorHora = sc.nextDouble();
		System.out.printf("Horas trabalhadas pelo(a) %s: ", f1.nome);
		f1.horas = sc.nextDouble();
		System.out.printf("Salário do(a) %s: $ %.2f", f1.nome, f1.salario());
		
		System.out.println("\n\nDados do segundo funcionário: ");
		System.out.print("Nome: ");
		f2.nome = sc.next();
		System.out.printf("Valor por hora do(a) %s: $ ", f2.nome);
		f2.valorHora = sc.nextDouble();
		System.out.printf("Horas trabalhadas pelo(a) %s: ", f2.nome);
		f2.horas = sc.nextDouble();
		System.out.printf("Salário do(a) %s: $ %.2f", f2.nome, f2.salario());
		
		double total = f1.salario() + f2.salario();
		System.out.println(String.format("\n\nTotal pago aos funcionários = $ %.2f", total));
		
		sc.close();
	}

}
