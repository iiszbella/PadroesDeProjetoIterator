public class Filtro {
    public static void listarProdutosDisponiveis(Catalogo catalogo) {
        System.out.println("Produtos disponíveis em estoque:");
        for (Produto produto : catalogo) {
            if (produto.isDisponivel()) {
                System.out.println("- " + produto.getNome());
            }
        }
    }
}