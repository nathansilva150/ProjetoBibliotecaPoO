package br.com.biblioteca_weg.model;

public class LivroDidatico extends Livro{
	private String disciplina;

	public LivroDidatico(int codigo, String titulo, String autor, int estoque, String disciplina) {
		super(codigo, titulo, autor, estoque);
		this.disciplina = disciplina;
	}

	public LivroDidatico() {
		super();
	}

	public String getDisciplina() {
		return disciplina;
	}

	public void setDisciplina(String disciplina) {
		this.disciplina = disciplina;
	}
	
	

}
