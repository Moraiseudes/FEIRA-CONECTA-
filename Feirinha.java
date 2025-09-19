import java.util.ArrayList;
import java.util.List;

public class Feirinha {
    private String nome;
    private String descricao;
    private String local;
    private String data;
    private List<Produto> produtos;

    public Feirinha(String nome, String descricao, String local, String data) {
        this.nome = nome;
        this.descricao = descricao;
        this.local = local;
        this.data = data;
        this.produtos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getLocal() {
        return local;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    @Override
    public String toString() {
        return "Feirinha: " + nome +
               "\nDescrição: " + descricao +
               "\nLocal: " + local +
               "\nData: " + data +
               "\nProdutos: " + produtos + "\n";
    }
}
