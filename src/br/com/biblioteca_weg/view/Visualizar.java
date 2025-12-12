package br.com.biblioteca_weg.view;

import java.util.List;
import java.util.Scanner;

import br.com.biblioteca_weg.model.Bibliotecario;
import br.com.biblioteca_weg.model.Leitor;
import br.com.biblioteca_weg.model.Livro;
import br.com.biblioteca_weg.model.LivroDidatico;
import br.com.biblioteca_weg.model.LivroLiterario;
import br.com.biblioteca_weg.model.LivroTecnico;

public class Visualizar {
	Scanner sc;

	public Visualizar() {
		sc = new Scanner(System.in);
	}

	public int menuPrincipalLeitor() {
		System.out.println("\n╔═══════════════════════════════════════════╗");
		System.out.println("║               MENU LEITOR                 ║");
		System.out.println("╠═══════════════════════════════════════════╣");
		System.out.println("║ 1 - Listar livros                         ║");
		System.out.println("║ 2 - Realizar empréstimos                  ║");
		System.out.println("║ 3 - Devolver livros                       ║");
		System.out.println("║ 4 - Consultar histórico pessoal           ║");
		System.out.println("║ 0 - Voltar ao menu inicial                ║");
		System.out.println("╚═══════════════════════════════════════════╝");
		System.out.print("Digite uma opção: ");
		int opcao = sc.nextInt();
		sc.nextLine();

		return opcao;
	}

	public int menuPrincipalBibliotecario() {
		System.out.println("\n╔═══════════════════════════════════════════╗");
		System.out.println("║            MENU BIBLIOTECÁRIO             ║");
		System.out.println("╠═══════════════════════════════════════════╣");
		System.out.println("║ 1 - Cadastrar livros                      ║");
		System.out.println("║ 2 - Alterar estoque                       ║");
		System.out.println("║ 3 - Consultar histórico de um leitor      ║");
		System.out.println("║ 0 - Voltar ao menu inicial                ║");
		System.out.println("╚═══════════════════════════════════════════╝");
		System.out.print("Digite uma opção: ");
		int opcao = sc.nextInt();
		sc.nextLine();

		return opcao;
	}

	public void menuLogin() {
		System.out.println("\n╔══════════════════════════════════════════╗");
		System.out.println("║               ABA DE LOGIN               ║");
		System.out.println("╠══════════════════════════════════════════╝");
		System.out.print("╠ Usuário: ");
		String nomeUsuario = sc.nextLine();
		System.out.print("╠ Senha: ");
		String senhaUsuario = sc.nextLine();
	}

	public int menuCadastroLivro() {
		System.out.println("\n╔═══════════════════════════════════════════╗");
		System.out.println("║ 1 - Cadastrar livro didático              ║");
		System.out.println("║ 2 - Cadastrar livro literário             ║");
		System.out.println("║ 3 - Cadastrar livro técnico               ║");
		System.out.println("╚═══════════════════════════════════════════╝");
		System.out.print("Digite uma opção: ");
		int opcao = sc.nextInt();
		sc.nextLine();
		
		return opcao;
	}
	
	public int menuRegistrarTipoUsuario() {
		System.out.println("\n╔═══════════════════════════════════════════╗");
		System.out.println("║           REGISTRO DE USUÁRIOS            ║");
		System.out.println("╠═══════════════════════════════════════════╣");
		System.out.println("║ 1 - Registrar novo leitor                 ║");
		System.out.println("║ 2 - Registrar novo bibliotecário          ║");
		System.out.println("╚═══════════════════════════════════════════╝");
		System.out.print("Digite uma opção: ");
		int opcao = sc.nextInt();
		sc.nextLine();

		return opcao;
	}
	public String usuarioLogin() {
		System.out.println("Digite o nome do usuário para LOGIN:");
		return sc.nextLine();
	}
	public String senhaLogin() {
		System.out.println("Digite a senha para LOGIN:");
		return sc.nextLine();
	}
	public int escolhaMenuIncial() {
		System.out.println("1 - Cadastrar Usuário");
		System.out.println("2 - Login Usuário");
		int escolha = sc.nextInt();
		limparScanner();
		return escolha;
	}
	public void exibirLivros(List<Livro> c) {
		for(int i =0;i < c.size();i++) {
			System.out.println("Autor" + c.get(i).getAutor());
			System.out.println("Titulo" + c.get(i).getTitulo());
			System.out.println("Código" + c.get(i).getCodigo());
		}
		
	}

	public String nomeDoLivroEmprestimo() {
		System.out.println("Digite o nome do livro que você quer emprestar:");
		return sc.nextLine();
	}

	public int codigoLivro() {
		System.out.println("Qual o código do livro:");
		int codigo = sc.nextInt();
		sc.nextLine();
		return codigo;
	}

	public String tituloLivro() {
		System.out.print("Qual o nome do livro: ");
		return sc.nextLine();
	}

	public String autorLivro() {
		System.out.print("Autor do livro: ");
		return sc.nextLine();
	}

	public int estoqueLivro() {
		System.out.print("Qual o estoque deste livro: ");
		int estoque = sc.nextInt();
		sc.nextLine();
		return estoque;
	}

	public String areaLivro() {
		System.out.print("Qual a área que este livro pertence: ");
		return sc.nextLine();
	}

	public String generoLivro() {
		System.out.print("Qual o gênero do livro: ");
		return sc.nextLine();
	}

	public String disciplinaLivro() {
		System.out.print("Qual a disciplina do livro: ");
		return sc.nextLine();
	}

	public String usuarioNome() {
		System.out.print("Nome do usuário: ");
		return sc.nextLine();
	}

	public long cpfUsuario() {
		System.out.print("Cpf do usuário: ");
		return sc.nextLong();
	}

	public String emailUsuario() {
		System.out.print("Qual o email do usuário: ");
		return sc.nextLine();
	}

	public String senhaUsuario() {
		System.out.print("Qual a senha do usuário: ");
		return sc.nextLine();
	}

	public String nivelAcessoBibliotecario() {
		System.out.print("Qual o nível de acesso do usuário: ");
		return sc.nextLine();
	}
	public String dataEmprestimo() {
		System.out.print("Qual a data do seu empréstimo: ");
		return sc.nextLine();
	}
	public String statusEmprestimoAoFazerPedido() {
		return "Em andamento";
	}
	
	public void limparScanner() {
		sc.nextLine();
	}

	public Leitor juncaoDeDadosLeitor() {
		String nome = usuarioNome();
		long cpf = cpfUsuario();
		limparScanner();
		String email = emailUsuario();
		String senha = senhaUsuario();

		Leitor leitor = new Leitor(nome, cpf, email, senha);
		return leitor;
	}

	public Bibliotecario juncaoDeDadosBibliotecario() {
		String nome = usuarioNome();
		long cpf = cpfUsuario();
		limparScanner();
		String email = emailUsuario();
		String senha = senhaUsuario();
		String nivelAcesso = nivelAcessoBibliotecario();

		Bibliotecario bibliotecario = new Bibliotecario(nome, cpf, email, senha, nivelAcesso);
		return bibliotecario;
	}
	
	public LivroDidatico juncaoDeDadosLivroDidatico() {
		int codigo = codigoLivro();
		String titulo = tituloLivro();
		String autor = autorLivro();
		int estoque = estoqueLivro();
		String disciplina = disciplinaLivro();
		
		LivroDidatico livroD = new LivroDidatico(codigo, titulo, autor, estoque, disciplina);
		return livroD;
	}
	
	public LivroLiterario juncaoDeDadosLivroLiterario() {
		int codigo = codigoLivro();
		String titulo = tituloLivro();
		String autor = autorLivro();
		int estoque = estoqueLivro();
		String genero = generoLivro();
		
		LivroLiterario livroL = new LivroLiterario(codigo, titulo, autor, estoque, genero);
		return livroL;
	}
	
	public LivroTecnico juncaoDeDadosLivroTecnico() {
		int codigo = codigoLivro();
		String titulo = tituloLivro();
		String autor = autorLivro();
		int estoque = estoqueLivro();
		String area = areaLivro();
		
		LivroTecnico livroT = new LivroTecnico(codigo, titulo, autor, estoque, area);
		return livroT;
	}

}
