/*
 * Programa para cadastrar livros em uma biblioteca.
 * Permite ao usuário inserir o título, autor e ano de lançamento de cada livro.
 * O programa continua solicitando informações até que o usuário digite "sair".
 * Após o cadastro, todos os livros cadastrados são exibidos no console.
 */
import java.util.ArrayList;
import java.util.Scanner;

// Definindo a estrutura do Livro
class Livro {

    private final String titulo;
    private final int anoLancamento;
    private final String autor;

    public Livro(String titulo, int anoLancamento, String autor) {
        this.titulo = titulo;
        this.anoLancamento = anoLancamento;
        this.autor = autor;
    }

    //formatar a exibição do livro no console
    @Override
    public String toString() {
        return "Título: '" + titulo + "' | Autor: " + autor + " | Ano: " + anoLancamento;
    }
}

// Classe principal 
public class Books {

    static ArrayList<Livro> biblioteca = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n --- Biblioteca de Livros ---");
            System.out.println("\n --- Menu de Opções ---");
            System.out.println("1. Cadastrar livro");
            System.out.println("2. Exibir livros");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o teclado

            switch (opcao) {
                case 1:
                    cadastrarLivros();
                    break;
                case 2:
                    exibirLivros();
                    break;
                case 3:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 3);

        scanner.close();
    }

    static void cadastrarLivros() {
        System.out.print("\nDigite o título do livro (ou 'sair' para encerrar): ");
        String titulo = scanner.nextLine();

        // Verificar se o usuário quer parar o programa antes de pedir o resto dos dados
        if (titulo.equalsIgnoreCase("sair")) {
            System.out.println("Encerrando cadastro de livros.");
            return;
        }

        System.out.print("Digite o autor do livro: ");
        String autor = scanner.nextLine();

        System.out.print("Digite o ano de lançamento: ");
        int ano = scanner.nextInt();
        scanner.nextLine(); // Limpa o teclado (evita bugs na próxima leitura)

        // Criar o objeto Livro e adicionar na biblioteca
        Livro novoLivro = new Livro(titulo, ano, autor);
        biblioteca.add(novoLivro);
        System.out.println("Livro adicionado com sucesso!");

    }

    static void exibirLivros() {
        for (Livro livro : biblioteca) {
            System.out.println(livro);
        }
    }
}
