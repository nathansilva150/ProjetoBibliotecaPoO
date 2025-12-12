package br.com.biblioteca_weg.model;

import java.util.List;
import java.util.ArrayList;

public class Bibliotecario extends Usuario {
	
	private String nivelAcesso;

	public Bibliotecario() {
		super();
		this.setNivelAcesso(""); 
	}

	public Bibliotecario(String nome, long cpf, String email, String senha, String nivelAcesso) {
		super(nome, cpf, email, senha);
		this.setNivelAcesso(nivelAcesso); 
	}

	public String getNivelAcesso() {
		return nivelAcesso;
	}

	public void setNivelAcesso(String nivelAcesso) {
		this.nivelAcesso = nivelAcesso;
	}
	
	@Override
	public void exibirInfo() {
		System.out.println("Nome: " + nome);
		System.out.println("Cpf: " + cpf);
		System.out.println("Email: " + email);
		System.out.println("Nível de acesso: " + nivelAcesso);
	}

}
