package br.com.biblioteca_weg.model;

public class LivroLiterario extends Livro{
	private String genero;

	public LivroLiterario() {
		super();
	}

	public LivroLiterario(int codigo, String titulo, String autor, int estoque, String genero) {
		super(codigo, titulo, autor, estoque);
		this.genero = genero;
	}
	
	@Override
	public void exibirDetalhes() {
		
	}
	
	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}
	
	
	
	
	

}
