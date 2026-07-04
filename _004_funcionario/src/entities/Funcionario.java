package entities;

public class Funcionario {

	public String nome;
	public double salarioBruto;
	public double imposto;
	
	public double salarioLiquido() {
		return salarioBruto - imposto;
	}
	
	public void aumentarSalario(double percentagem) {
		this.salarioBruto += salarioBruto * percentagem / 100;
	}

	@Override
	public String toString() {
		return "[Nome: " + nome + ", Salário líquido = $ " + salarioLiquido() + "]";
	}
	
}
