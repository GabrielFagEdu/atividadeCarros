package main;
import main.CadastrarCarro;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
	
	public static void main(String[] args) {
		popularLista();
		mostrarMenu();

	}
	
	static List<CadastrarCarro> CadastrarCarro = new ArrayList<>();
	static Scanner scan = new Scanner(System.in);

	public static void popularLista() {
		CadastrarCarro carro = new CadastrarCarro("Nivus", 1, "azul");
		CadastrarCarro carroDois = new CadastrarCarro("Tiguan", 2, "Rosa");
		CadastrarCarro carroTres = new CadastrarCarro("BYD King", 3, "PretO");

		main.Principal.CadastrarCarro.add(carro);
		main.Principal.CadastrarCarro.add(carroDois);
		main.Principal.CadastrarCarro.add(carroTres);
	}
	
	public static void mostrarMenu() {
		System.out.println("\n \n === Armazem dos Carros ===");
		System.out.println("Digite 1 Para Listar os Carros");
		System.out.println("Digite 2 Para Cadastrar Carros");
		System.out.println("Digite 3 Para Remover Carros");
		System.out.println("Digite 4 Para Filtrar por Cores");
		System.out.println("Digite 5 Para Filtrar Por Modelo");
		System.out.println("Digite 0 Para Terminar a Sessão");
	int resposta = scan.nextInt();
	scan.nextLine();
	
	switch (resposta) {
	case 1:
	ListarCarros();
	break;
	case 2:
	CadastrarCarro();
	break;
	case 3:
	RemoverCarros();
	break;
	case 4:
	FiltrarCor();
	break;
	case 5:
	FiltrarModelo();
	break;
	case 0:
		break;
	default:
		System.out.println("\n \n \nInforme uma opção válida!");
		mostrarMenu();
		break;
	}
	}
	
	
	public static void ListarCarros() {
		  for (CadastrarCarro carro : CadastrarCarro) {
		        System.out.println("\n \n A vaga: " + carro.getVaga() + " | Tem o carro: " + carro.getNome());
		    }
		mostrarMenu();
	}
	
public static void CadastrarCarro() {
CadastrarCarro carro = new CadastrarCarro();
System.out.println("\n \n Cadastro de Veículo!");
System.out.println("Preencha com o NOME do Veículo!");
carro.setNome(scan.nextLine());
System.out.println("Preencha com o NÚMERO DA VAGA para o Veículo!");
carro.setVaga(scan.nextInt());
scan.nextLine();

if(verificaVaga(carro.getVaga())) {
	System.out.println("Essa vaga já existe tente outra! ");
	mostrarMenu();
	return;
}
System.out.println("Preencha com a COR do Veículo!");
carro.setCor(scan.nextLine());

System.out.println("Carro Cadastrado com Sucesso!");
Principal.CadastrarCarro.add(carro);
mostrarMenu();
}

public static boolean verificaVaga(int vaga) {
	for(CadastrarCarro c : CadastrarCarro) {
		if(c.getVaga() == vaga) {
			return true;
			}
		}
	return false;
	}


public static void RemoverCarros() {
	System.out.println("\n \n0 - Para Cancelar");
	int escolhaUsuario = scan.nextInt() - 1;
	if(escolhaUsuario == -1) {
		mostrarMenu();
		}
	if (escolhaUsuario >= 0 && escolhaUsuario < CadastrarCarro.size()) {
		CadastrarCarro.remove(escolhaUsuario);
		System.out.println("Carro removido com sucesso!");
		RemoverCarros();
	} else {
		System.out.println("Informe um Carro válido");
		RemoverCarros();
	}
	}

public static void FiltrarCor() {
	System.out.println("\n \nDIGITE A COR QUE DESEJA PESQUISAR: \n");
	String cor = scan.nextLine();
	for(CadastrarCarro carro : CadastrarCarro) {
	if(carro.getCor().equalsIgnoreCase(cor)){
		System.out.println("O CARRO É : " + carro.getNome() + " Com a Cor " + carro.getCor());
		mostrarMenu();
	}
	}
	System.out.println("Sem correpondência!");
	mostrarMenu();
}

public static void FiltrarModelo() {
	boolean encontrou =false;
	System.out.println("\n \n DIGITE O MODELO QUE DESEJA PESQUISAR: \n");
	String nome = scan.nextLine();
	for(CadastrarCarro carro : CadastrarCarro) {
	if(carro.getNome().toLowerCase().contains(nome)){
		System.out.println("O CARRO É : " + carro.getNome() + " Com a Cor " + carro.getCor() + " Na Vaga: " + carro.getVaga());
	encontrou = true;
	}
	}if(!encontrou) {	System.out.println("Sem correpondência!");
	mostrarMenu();
}
}
}

