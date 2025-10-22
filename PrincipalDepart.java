package Relaçãoentreclasses;

public class PrincipalDepart {

	public static void main(String[] args) {
		Departamento departamento = new Departamento("2");
		Empresa empresa = new Empresa("Empresa x", "2");
		System.out.println("O nome da empresa é: " + empresa.getNome());
		System.out.println("O nome do departamento é: " + departamento.getNome());
		
		
		
		
		Autor autor = new Autor("Jhonas");
		Livro livro = new Livro("");
	}

}
