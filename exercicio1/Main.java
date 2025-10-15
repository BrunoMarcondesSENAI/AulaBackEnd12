package relacaoClasses.exercicio1;

public class Main {
	public static void main(String[] args) {
		
		Departamento departamento = new Departamento ("8C");
		Empresa empresa = new Empresa("3M", departamento);
		
		System.out.println("A empresa "+empresa.getNome() + " tem o departamento "+ departamento.getNome());
	}

}