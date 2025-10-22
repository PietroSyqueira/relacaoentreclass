package Relaçãoentreclasses;

public class Livro {
	private String titulo;
	private Autor autor;
	
	public Livro(String titulo, Autor autor) {
		this.autor = autor;
		this.titulo = titulo;
	}
	
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo){
		this.titulo = titulo;
	}
	
	public Autor getAutor() {
		return autor;
	}
	public void setAutor(Autor Autor) {
		this.autor = Autor;
	}
	
	
	
}
