public class Produtos {

    //Declarando atributos
    private String nome;
    private double preco;

// =============================================

    //Construtor

    public Produtos(String nome, double preco) {

        //Inicializando os atributos dentro do construtor
        this.nome = nome;
        this.preco = preco;
    } //Final do Construtor

// =============================================

    //Implementando os métodos de GET e SET

    //Métodos - Nome
    public String getNome() {return nome;} //get
    //(i) Sem set

    //Métodos - preco
    public double getPreco() {return preco;} //get
    //(i) Sem set

// =============================================

    //Implementando os Métodos comportamentais

    //imprimirInformações()

    public void imprimirInformacoes() { //declara o metodo
        System.out.println("Produto: " + nome + " | " + "Preço: R$" + preco);
    }
}
