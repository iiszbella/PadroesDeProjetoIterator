import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Catalogo implements Iterable<Produto> {
    private List<Produto> produtos;

    public Catalogo(Produto... produtos) {
        this.produtos = Arrays.asList(produtos);
    }

    @Override
    public Iterator<Produto> iterator() {
        return produtos.iterator();
    }
}
