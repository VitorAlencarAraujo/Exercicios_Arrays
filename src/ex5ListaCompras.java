import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex5ListaCompras {

    static void main() {

        /*Exibir um menu de opções para esta lista de compras: 1 - Adicionar a lista, 2 - Pesquisar item, 3 - Remover item, 4 - Alterar item, 5 - Listar produtos, 6 - Sair
     para a opção 1 solicitar ao usuário digitar produtos para compra até digitar a palavra "sair"
     para a opção 2 solicitar um produto a ser pesquisado na lista. se encontrar o produto, exibir o mesmo senão exibir produto não encontrado;
     para  a opção 3 solicitar o nome do produto a ser removido da lista. se encontrar, exibir na tela "produto encontrado" senão exibir "produto não encontrado";
     para a opção 4 solicitar o nome do produto a ser alterado. se encontrar exibir na tela "produto alterado com sucesso" senão exibir "produto não encontrado"
     para a opção 5 listar todos os produtos cadastrados. se não houver produtos cadastrados, exibir a mensagem "Lista vazia" senão exibir os produtos cadastrados.
     para a opção 6 sair do programa e exibir na tela "Programa encerrado com sucesso!".*/

        Scanner sc = new Scanner(System.in);
        List<String> listaCompras = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n===== LISTA DE COMPRAS =====");
            System.out.println("1 - Adicionar à lista");
            System.out.println("2 - Pesquisar item");
            System.out.println("3 - Remover item");
            System.out.println("4 - Alterar item");
            System.out.println("5 - Listar produtos");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    while (true) {

                        System.out.print("Digite um produto (ou 'sair' para voltar ao menu): ");
                        String produto = sc.nextLine();

                        if ("sair".equalsIgnoreCase(produto)) {
                            break;
                        }

                        listaCompras.add(produto);
                        System.out.println("Produto adicionado com sucesso!");
                    }

                    break;

                case 2:

                    System.out.print("Digite o produto que deseja pesquisar: ");
                    String pesquisa = sc.nextLine();

                    if (listaCompras.contains(pesquisa)) {

                        System.out.println("Produto encontrado: " + pesquisa);

                    } else {

                        System.out.println("Produto não encontrado.");
                    }

                    break;

                case 3:

                    System.out.print("Digite o produto que deseja remover: ");
                    String remover = sc.nextLine();

                    if (listaCompras.contains(remover)) {

                        listaCompras.remove(remover);
                        System.out.println("Produto encontrado e removido com sucesso!");

                    } else {

                        System.out.println("Produto não encontrado.");
                    }

                    break;

                case 4:

                    System.out.print("Digite o produto que deseja alterar: ");
                    String antigo = sc.nextLine();

                    if (listaCompras.contains(antigo)) {

                        // Pega o indice | posição daquele produto no array
                        int indice = listaCompras.indexOf(antigo);

                        // Pergunta qual sera o novo produto
                        System.out.print("Digite o novo nome do produto: ");
                        String novoProduto = sc.nextLine();

                        // Coloca o novo produto no mesmo lugar do produto antigo
                        listaCompras.set(indice, novoProduto);

                        System.out.println("Produto alterado com sucesso!");

                    } else {

                        System.out.println("Produto não encontrado.");
                    }

                    break;

                case 5:

                    if (listaCompras.isEmpty()) {

                        System.out.println("Lista vazia.");

                    } else {

                        System.out.println("\n===== PRODUTOS CADASTRADOS =====");

                        for (String produto : listaCompras) {

                            System.out.println("- " + produto);
                        }
                    }

                    break;

                case 6:

                    System.out.println("Programa encerrado com sucesso!");
                    break;

                default:

                    System.out.println("Opção inválida!");
            }

        } while (opcao != 6);
    }
}