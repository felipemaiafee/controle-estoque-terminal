import java.util.Scanner;

public class EstoqueService {

    public void mostrarDados(Produto produto) {
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Quantidade: " + produto.getQuantidade());
        System.out.println("Preço: " + produto.getPreco());
    }

    public void adicionarEstoque(Produto produto, int quantidade) {
        produto.setQuantidade(produto.getQuantidade() + quantidade);
        System.out.println(quantidade + " " + produto.getNome() + " adicionado ao estoque.");
        System.out.println("Quantidade atualizada: " + produto.getQuantidade());
    }

    public void removerEstoque(Produto produto, int quantidade) {

        if (quantidade > produto.getQuantidade()) {
            System.out.println("Estoque insuficiente para remover essa quantidade.");
        } else {
            produto.setQuantidade(produto.getQuantidade() - quantidade);
            System.out.println(quantidade + " " + produto.getNome() + " removido do estoque.");
            System.out.println("Quantidade atualizada: " + produto.getQuantidade());
        }

    }

    public void calcularValorEmEstoque(Produto produto) {
        double valorTotal = produto.getPreco() * produto.getQuantidade();
        System.out.println("Você tem " + produto.getQuantidade() + " de " + produto.getNome() + " no estoque.");
        System.out.println("Totalizando: R$ " + valorTotal);
    }

    public void atualizarPreco(Produto produto) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Qual valor você deseja colocar no produto? ");
        double novoPreco = scan.nextDouble();
        produto.setPreco(novoPreco);
    }



}
