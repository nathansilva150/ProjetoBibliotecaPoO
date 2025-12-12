package br.com.biblioteca_weg.service;

import java.util.ArrayList;
import java.util.List;
import br.com.biblioteca_weg.model.*;
import br.com.biblioteca_weg.view.Visualizar;

public class Services {
	private Visualizar visualizar = new Visualizar();

	List<Livro> listaDeLivros;
	List<Usuario> cadastrosDeUsuarios;
	List<Livro> livrosEmprestados;

	public Services() {
		listaDeLivros = new ArrayList<>();
		cadastrosDeUsuarios = new ArrayList<>();
		livrosEmprestados = new ArrayList<>();
	}

	public void menuInicial(int opcao) {

		switch (opcao) {

		case 1 -> {
			cadastrarUsuario();
		}

		case 2 -> {
			String usuario = visualizar.usuarioLogin();
			String senha = visualizar.senhaLogin();

			for (Usuario a : cadastrosDeUsuarios) {
				if (a.getNome().equals(usuario) && a.getSenha().equals(senha)) {
					if (a instanceof Leitor) {
						int opcaoLeitor;
						do {
						opcaoLeitor = visualizar.menuPrincipalLeitor();
						menuLeitor(opcaoLeitor);
						}while(opcaoLeitor != 0);
						
					} else if (a instanceof Bibliotecario) {
						int opcaoBibliotecario;
						do {
						opcaoBibliotecario = visualizar.menuPrincipalBibliotecario();
						menuBibliotecario(opcaoBibliotecario);
						}while(opcaoBibliotecario != 0);
						
					}
				}
			}

		}

		
}
	}
	public void menuLeitor(int opcao) {
		switch(opcao) {
		case 1 -> {
			visualizar.exibirLivros(listaDeLivros);
		}
		}
	}

	public void menuBibliotecario(int opcao) {

		
			switch (opcao) {
			case 1 -> {

				int opcaoTipoLivro = visualizar.menuCadastroLivro();
				switch (opcaoTipoLivro) {
				case 1:
					Livro livroD = visualizar.juncaoDeDadosLivroDidatico();
					listaDeLivros.add(livroD);
					break;
				case 2:
					Livro livroL = visualizar.juncaoDeDadosLivroLiterario();
					listaDeLivros.add(livroL);
					break;
				case 3:
					Livro livroT = visualizar.juncaoDeDadosLivroTecnico();
					listaDeLivros.add(livroT);
					break;
				}
			}
			case 2 -> {
				System.out.println("Opção 2");
			}
			case 3 -> {
				System.out.println("Opção 3");
			}
			case 4 -> {
				
			}
			}
		
	}

	public void cadastrarUsuario() {
		int opcao = visualizar.menuRegistrarTipoUsuario();
		switch (opcao) {

		case 1 -> {
			Leitor leitor = visualizar.juncaoDeDadosLeitor();
			cadastrosDeUsuarios.add(leitor);
		}
		case 2 -> {
			Bibliotecario bibliotecario = visualizar.juncaoDeDadosBibliotecario();
			cadastrosDeUsuarios.add(bibliotecario);
			break;
		}

		}

	}

	public void fazerEmprestimo(Leitor leitor) {
		String nomeLivro = visualizar.nomeDoLivroEmprestimo();
		for (Livro c : listaDeLivros) {
			if (c.getTitulo().equalsIgnoreCase(nomeLivro)) {
				livrosEmprestados.add(c);

				String nome = leitor.getNome();
				String dataEmprestimo = visualizar.dataEmprestimo();
				String dataDevolucao = null;
				String status = visualizar.statusEmprestimoAoFazerPedido();
				EmprestimoDevolucao emprestimo = new EmprestimoDevolucao(nome, c, dataEmprestimo, dataDevolucao,
						status);

			}
		}
	}

}
