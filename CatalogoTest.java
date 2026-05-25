public class CatalogoTest {
    public static void main(String[] args) {

        Catalogo catalogo1 = new Catalogo(
                new Produto("Notebook Dell", true),
                new Produto("Mouse Logitech", false),
                new Produto("Camiseta Nike", true),
                new Produto("Geladeira Brastemp", false)
        );
        System.out.println("=== Teste 1: Produtos mistos ===");
        Filtro.listarProdutosDisponiveis(catalogo1);

        Catalogo catalogo2 = new Catalogo(
                new Produto("Smartphone Samsung", true),
                new Produto("Tablet Apple", true),
                new Produto("Monitor LG", true)
        );
        System.out.println("\n=== Teste 2: Todos disponíveis ===");
        Filtro.listarProdutosDisponiveis(catalogo2);

        Catalogo catalogo3 = new Catalogo(
                new Produto("Impressora HP", false),
                new Produto("Teclado Mecânico", false)
        );
        System.out.println("\n=== Teste 3: Nenhum disponível ===");
        Filtro.listarProdutosDisponiveis(catalogo3);
        
        Catalogo catalogo4 = new Catalogo();
        System.out.println("\n=== Teste 4: Catálogo vazio ===");
        Filtro.listarProdutosDisponiveis(catalogo4);
    }
}
