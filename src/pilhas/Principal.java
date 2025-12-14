package pilhas;

import java.util.Scanner; // Importa a classe Scanner do pacote java.util para permitir leitura de dados do usuário
import java.util.InputMismatchException;

public class Principal { // Classe pública principal que contém o método main
	
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in); // Cria um objeto Scanner para capturar a entrada do usuário pelo teclado
        Pilha pilha = new Pilha(); // Cria um novo objeto Pilha usando o construtor definido na classe Pilha

        int opcao = -1; // Variável para armazenar a opção escolhida pelo usuário no menu

        // Loop que mantém o programa em execução até o usuário escolher a opção 0 (Sair)
        while (opcao != 0) {
            System.out.println("\nEscolha sua opção:");
            System.out.println("1 – Empilhar");
            System.out.println("2 – Desempilhar");
            System.out.println("3 – Exibir os nós da pilha");
            System.out.println("4 – Verificar se a pilha está vazia");
            System.out.println("0 – Sair");
            System.out.print("Opção: ");

         // ESCREVER SÓ AQUI PRIMEIRO! opcao = ler.nextInt(). Tratar a exception depois
            
            opcao = ler.nextInt();
           
            // Estrutura switch para processar a opção escolhida
            switch (opcao) {
            case 1: // Empilhar
            	
            	/* ESSE PRIMEIRO!!
            	 * System.out.print("Digite um valor inteiro para empilhar: "); 
            	 * int valor = ler.nextInt(); // Lê o valor digitado. variável local
            	 * pilha.empilhar(valor); Chama o método empilhar que pertence ao objeto pilha 
            	 * break;
            	 */
            	
            	//Tratamento de exceção
                try {
                    System.out.print("Digite um valor inteiro para empilhar: ");
                    int valor = ler.nextInt(); // tentativa de leitura do inteiro
                    pilha.empilhar(valor);     // empilha o valor lido
                } catch (InputMismatchException e) { // É a exceção específica lançada pelo método nextInt() quando a entrada não é um número inteiro.
                    System.out.println("Erro: você deve digitar um número inteiro.");
                    ler.nextLine(); // limpa o buffer para evitar loop infinito
                }
                break;


                case 2: // Desempilhar
                    int removido = pilha.desempilhar(); // recebe o valorRemovido do método desempilhar
                    if (removido != -1) { // -1 indica que a pilha estava vazia
                        System.out.println("Valor removido: " + removido);
                    }
                    else {
                    	System.out.println("Não há valores para remover.");
                    }
                    break;

                case 3: // Exibir todos os elementos da pilha
                    pilha.exibir();
                    break;

                case 4: // Verificar se a pilha está vazia
                    if (pilha.estaVazia()) {
                        System.out.println("A pilha está vazia.");
                    } else {
                        System.out.println("A pilha NÃO está vazia.");
                    }
                    break;

                case 0: // Sair do programa
                    System.out.println("Encerrando o programa...");
                    break;

                default: // Opção inválida
                    System.out.println("Opção inválida!");
            }
        }

        ler.close(); // Fecha o Scanner para evitar vazamento de recurso
    }
}
