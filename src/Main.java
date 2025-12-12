import br.com.biblioteca_weg.model.EmprestimoDevolucao;
import br.com.biblioteca_weg.service.Services;
import br.com.biblioteca_weg.view.Visualizar;

public class Main {

	public static void main(String[] args) {
		EmprestimoDevolucao emprestimo = new EmprestimoDevolucao();
		Services services = new Services();
		Visualizar visualizar = new Visualizar();
		int opcao = 23;
		
		do {
			opcao = visualizar.escolhaMenuIncial();
			services.menuInicial(opcao);	
		} while (opcao != 8);
		
	}

}
