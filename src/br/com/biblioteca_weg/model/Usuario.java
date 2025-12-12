package br.com.biblioteca_weg.model;

public class Usuario {
	
	protected String nome;
	protected long cpf;
	protected String email;
	protected String senha;
	
	public Usuario() {
		this.nome = "";
		this.cpf = 0L;
		this.email = "";
		this.senha = "";
	}
	
	public Usuario(String nome, long cpf, String email, String senha) {
		this.nome = nome;
		this.cpf = cpf;
		this.email = email;
		this.senha = senha;
	}
	
	public void exibirInfo() {
		System.out.println("Nome: " + nome);
		System.out.println("Cpf: " + cpf);
		System.out.println("Email: " + email);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public long getCpf() {
		return cpf;
	}

	public void setCpf(long cpf) {
		this.cpf = cpf;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	
}
