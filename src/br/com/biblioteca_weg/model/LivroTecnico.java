package br.com.biblioteca_weg.model;

public class LivroTecnico extends Livro{
	private String area;

	public LivroTecnico(int codigo, String titulo, String autor, int estoque, String area) {
		super(codigo, titulo, autor, estoque);
		this.area = area;
	}

	public LivroTecnico() {
		super();
	}
	
	@Override
	public void exibirDetalhes() {
		
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}
	
	

}
