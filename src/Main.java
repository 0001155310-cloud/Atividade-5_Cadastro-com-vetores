import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        //Declarando variáveis
        Scanner sc = new Scanner(System.in);
        int quantidade = 0;
        double preco;
        String nome;


        // Perguntando quantos produtos serão cadastrados
        System.out.print("\n ========== Sistema de Cadastro com Vetor ========");
        System.out.print("\nQuantos produtos deseja cadastrar? ");
        quantidade = sc.nextInt(); //recebe o valor do usuário
        sc.nextLine(); // limpar o buffer antes de ler o nome


        // Criando o array de produtos
        Produtos[] produtos = new Produtos[quantidade];

        // Cadastrando os produtos
        for (int i = 0; i < quantidade; i++) {
            System.out.println("\n--- Produto " + (i + 1) + " --- ");
            System.out.print("Nome: ");
            nome = sc.nextLine();

            System.out.print("Preço: R$ ");
            preco = sc.nextDouble();
            sc.nextLine(); // limpar buffer

            produtos[i] = new Produtos(nome, preco);
        }

        // Imprimir todas as informações
        System.out.println("\n=== Produtos Cadastrados ===");
        for (int i = 0; i < produtos.length; i++) {
            produtos[i].imprimirInformacoes();
        }

        // Encontrando o produto mais caro
        Produtos maisCaro = produtos[0];
        for (int i = 1; i < produtos.length; i++) {
            if (produtos[i].getPreco() > maisCaro.getPreco()) {
                maisCaro = produtos[i];
            }
        }

        // Exibindo o mais caro
        System.out.println("\n--- Produto mais caro --- ");
        System.out.println("Produto mais caro: " + maisCaro.getNome() + " | Preço: R$" + maisCaro.getPreco());

        sc.close();
    }
}

