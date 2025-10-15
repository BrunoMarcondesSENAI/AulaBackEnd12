package relacaoClasses.exercicio2;

public class Main {
	public static void main(String[] args) {

		Livro livro = new Livro("A Divina Comédia", "Dante");

		System.out.println(livro.getTitulo() + " foi escrito por " + livro.getAutor());
	}

}