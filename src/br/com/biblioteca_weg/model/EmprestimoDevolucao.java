package br.com.biblioteca_weg.model;

import java.util.ArrayList;
import java.util.List;

public class EmprestimoDevolucao {
	
	private static int numero;
	private String leitor;
	private Livro livros;
	private String dataEmprestimo;
	private String dataDevolucao;
	private String status;
	
	public EmprestimoDevolucao(String leitor, Livro livros, String dataEmprestimo,String dataDevolucao, String status) {
		EmprestimoDevolucao.numero++;
		this.leitor = leitor;
		this.livros = livros;
		this.dataEmprestimo = dataEmprestimo;
		this.dataDevolucao = dataDevolucao;
		this.status = status;
	}
	
	public EmprestimoDevolucao() {
		EmprestimoDevolucao.numero++;
		this.leitor = "";
		this.livros = null;
		this.dataEmprestimo = "";
		this.dataDevolucao = "";
		this.status = "";
	}


	public void setNumero(int numero) {
		EmprestimoDevolucao.numero = numero;
	}
	
	public int getNumero() {
		return numero;
	}

	public String getLeitor() {
		return leitor;
	}

	public void setLeitor(String leitor) {
		this.leitor = leitor;
	}

	public Livro getLivros() {
		return livros;
	}

	public void setLivros(Livro livros) {
		this.livros = livros;
	}

	public String getDataEmprestimo() {
		return dataEmprestimo;
	}

	public void setDataEmprestimo(String dataEmprestimo) {
		this.dataEmprestimo = dataEmprestimo;
	}

	public String getDataDevolucao() {
		return dataDevolucao;
	}

	public void setDataDevolucao(String dataDevolucao) {
		this.dataDevolucao = dataDevolucao;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
