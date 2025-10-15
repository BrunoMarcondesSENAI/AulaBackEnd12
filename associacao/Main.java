package relacaoClasses.associacao;

public class Main {
	public static void main(String[] args) {

		Universidade universidade = new Universidade("USP");

		Estudante estudante = new Estudante("Jõao", universidade);

		System.out.println("Estudante: " + estudante.getNome() + "\nUniversidade: " + universidade.getNome());
	}

}