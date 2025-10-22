package Relaçãoentreclasses;

public class Empresa {
	private String nome;
	private Departamento Departamento;
	
	public Empresa(String nome, String departamento) {
		this.nome =nome;
		this.Departamento = Departamento;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
}
