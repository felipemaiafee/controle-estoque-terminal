import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void exibirMenu() {

        int opcao;

        System.out.println("\n===== CONTROLE DE ESTOQUE =====");
        System.out.println("1 - Mostrar produto");
        System.out.println("2 - Adicionar estoque");
        System.out.println("3 - Remover estoque");
        System.out.println("4 - Atualizar preço");
        System.out.println("5 - Calcular valor total");
        System.out.println("6 - Verificar estoque baixo");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static Produto criarProduto() {

        Scanner scan = new Scanner(System.in);

        Produto produto = new Produto();

        System.out.println("\n===== CRIAR PRODUTO =====");

        System.out.print("Nome do produto: ");
        produto.setNome(scan.nextLine());

        System.out.print("Quantidade inicial: ");
        produto.setQuantidade(scan.nextInt());

        System.out.print("Preço do produto: ");
        produto.setPreco(scan.nextDouble());

        System.out.println("Produto criado com sucesso!");

        return produto;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        EstoqueService estoque = new EstoqueService();
        Produto produto = criarProduto();

        int opcao;

        do {
            exibirMenu();
            opcao = scan.nextInt();

            switch (opcao) {
                case 1:
                    estoque.mostrarDados(produto);
                    break;

                case 2:
                    System.out.println("Quantidade para adicionar: ");
                    int add = scan.nextInt();
                    estoque.adicionarEstoque(produto, add);
                    break;

                case 3:
                    System.out.println("Quantidade para remover: ");
                    int remove = scan.nextInt();
                    estoque.removerEstoque(produto, remove);
                    break;

                case 4:
                    estoque.atualizarPreco(produto);
                    break;

                case 5:
                    estoque.calcularValorEmEstoque(produto);
                    break;
            }


        } while (opcao != 0);
    }
}