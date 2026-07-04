package entities;

public class Estudante {

	public String nome;
	public double nota1;
	public double nota2;
	public double nota3;
	
	public double notaFinal() {
		return nota1 + nota2 + nota3;
	}
	
	public double pontosFalta() {
		if (notaFinal() >= 60.0) {
			return 0.0;
		} else {
			return 60.0 - notaFinal();
		}
	}
}
