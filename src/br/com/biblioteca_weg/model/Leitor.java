package br.com.biblioteca_weg.model;

import java.util.List;
import java.util.ArrayList;

public class Leitor extends Usuario {
	
	public Leitor() {
		super();
	}

	public Leitor(String nome, long cpf, String email, String senha) {
		super(nome, cpf, email, senha);
	}
	
	@Override
	public void exibirInfo() {
		System.out.println("Nome: " + nome);
		System.out.println("Cpf: " + cpf);
		System.out.println("Email: " + email);
		System.out.println("Lista de empréstimos: " + 0);
	}
	
}
