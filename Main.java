import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GerenciadorFeirinhas gerenciador = new GerenciadorFeirinhas();

        while (true) {
            System.out.println("\n=== FEIRA CONECTA ===");
            System.out.println("1. Criar Feirinha");
            System.out.println("2. Listar Feirinhas");
            System.out.println("3. Editar Feirinha");
            System.out.println("4. Buscar Feirinha por Local");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome da feirinha: ");
                    String nome = sc.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();
                    System.out.print("Local: ");
                    String local = sc.nextLine();
                    System.out.print("Data: ");
                    String data = sc.nextLine();

                    Feirinha feirinha = new Feirinha(nome, descricao, local, data);

                    System.out.print("Quantos produtos deseja cadastrar? ");
                    int qtd = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < qtd; i++) {
                        System.out.print("Nome do produto: ");
                        String produtoNome = sc.nextLine();
                        feirinha.adicionarProduto(new Produto(produtoNome));
                    }

                    gerenciador.adicionarFeirinha(feirinha);
                    break;

                case 2:
                    gerenciador.listarFeirinhas();
                    break;

                case 3:
                    System.out.print("Nome da feirinha a editar: ");
                    String nomeEditar = sc.nextLine();
                    System.out.print("Nova descrição: ");
                    String novaDescricao = sc.nextLine();
                    System.out.print("Novo local: ");
                    String novoLocal = sc.nextLine();
                    System.out.print("Nova data: ");
                    String novaData = sc.nextLine();
                    gerenciador.editarFeirinha(nomeEditar, novaDescricao, novoLocal, novaData);
                    break;

                case 4:
                    System.out.print("Informe o local para buscar: ");
                    String buscaLocal = sc.nextLine();
                    gerenciador.buscarPorLocal(buscaLocal);
                    break;

                case 5:
                    System.out.println("Saindo... te vejo em breve!");
                    sc.close();
                    return;

                default:
                    System.out.println("Desculpe ,opção inválida.");
            }
        }
    }
}
