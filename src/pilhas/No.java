package pilhas;

public class No { //classe pública, pode ser usada por outras classes
    int dado; // variável de instância, criada dentro da classe (cada nó possui sua própria cópia de "dado")
    No proximo; //variável de instância para ligar um nó ao próximo nó

    //método construtor
    public No(int valor) { // recebe o parâmetro int valor quando criado
        this.dado = valor; // atribui à variável dado do nó o valor passado como parâmetro
        this.proximo = null; // ao ser criado, o nó não está ligado a nenhum outro. A ligação será feita posteriormente pela estrutura da pilha
    }
}
