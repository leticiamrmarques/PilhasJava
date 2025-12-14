package pilhas;

//funcionamento: sempre insere no topo e sempre remove do topo

public class Pilha {//classe pública

    private No topo; //declara a variável topo do tipo nó. Ela é privada, apenas a classe Pilha pode acessa para não corromper a ordem da pilha

    //método construtor
    public Pilha() {
        topo = null; // a pilha começa vazia
    }

    //Cada nó guarda o endereço do próximo (lista encadeada, não usa array ou posições numéricas)
    // Método Empilhar para adicionar um novo elemento na pilha (sem retorno)
    public void empilhar(int valor) { //método publico que recebe um valor inteiro e não retorna nada
        No novo = new No(valor); //cria um novo nó contendo o valor passado como parâmetro
        novo.proximo = topo; //acessa o atributo "proximo" do objeto "novo" na classe "nó" e atribui a ele o topo atual
        topo = novo; //agora o topo recebe o novo valor passado como parâmetro
        System.out.println("Valor " + valor + " empilhado.");
    }
    
    // Verificar se a pilha está vazia
    public boolean estaVazia() { //retorna tipo booleano
        return topo == null; //retorna true se não há nó no topo. retorna false caso contrário.
    }

    // Método Desempilhar para retirar o elemento da pilha
    public int desempilhar() { //retorna um inteiro
        if (estaVazia()) { //se está vazia
            return -1; //Valor de erro indicando que não foi possível remover
        }
        int valorRemovido = topo.dado; //guarda o valor que está no topo. Acessa a variável "dado" do objeto "topo" na classe nó.
        topo = topo.proximo; //o novo topo recebe o valor do antigo próximo
        return valorRemovido; //retorna o valor removido
    }

    
    // Método Exibir nós
    public void exibir() { //sem retorno
        if (estaVazia()) {
            System.out.println("A pilha está vazia!");
            return; //para a execução do método
        }

        System.out.println("Elementos da pilha:");
        No atual = topo; // ponteiro auxiliar para percorrer a pilha toda. começa no topo.
        while (atual != null) { //percorre enquanto existir nó
            System.out.println(atual.dado); // 	Imprime o valor de cada nó
            atual = atual.proximo; //o ponteiro avança para o próximo nó
        }
    }
}

