import java.util.ArrayList;
import java.util.List;

public class GerenciadorFeirinhas {
    private List<Feirinha> feirinhas = new ArrayList<>();

    // Aqui cria as feirinhas
    public void adicionarFeirinha(Feirinha feirinha) {
        feirinhas.add(feirinha);
        System.out.println(" Uhu! Feirinha adicionada com sucesso!");
    }

    // Aqui lista as feirinhas
    public void listarFeirinhas() {
        if (feirinhas.isEmpty()) {
            System.out.println("Eita! Nenhuma feirinha cadastrada.");
        } else {
            for (Feirinha f : feirinhas) {
                System.out.println(f);
            }
        }
    }

    // Aqui é pra editar informações sobre a feirinha
    public void editarFeirinha(String nome, String novaDescricao, String novoLocal, String novaData) {
        for (Feirinha f : feirinhas) {
            if (f.getNome().equalsIgnoreCase(nome)) {
                f.setDescricao(novaDescricao);
                f.setLocal(novoLocal);
                f.setData(novaData);
                System.out.println("Uhu! Feirinha atualizada com sucesso!");
                return;
            }
        }
        System.out.println("Ah não! Feirinha não encontrada.");
    }

    // Aqui é pra simular a busta de uma feirinha pelo mapa interativo)
    public void buscarPorLocal(String local) {
        boolean encontrado = false;
        for (Feirinha f : feirinhas) {
            if (f.getLocal().equalsIgnoreCase(local)) {
                System.out.println(f);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Ah não! Nenhuma feirinha encontrada neste local.");
        }
    }
}
