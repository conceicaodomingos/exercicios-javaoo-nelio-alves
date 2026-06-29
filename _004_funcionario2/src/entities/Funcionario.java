/*
 * Ler os dados (nome, valor por hora, horas) de dois funcionários. No final, mostrar o valor total
 */

package entities;

public class Funcionario {

	public String nome;
	public double valorHora;
	public double horas;
	
	public double salario() {
		return valorHora * horas;
	}
}
