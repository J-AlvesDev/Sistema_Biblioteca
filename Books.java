import java.util.ArrayList;
import java.util.Scanner;

// Definindo a estrutura do Livro
class Livro {
    private String titulo;
    private int anoLancamento;
    private String autor;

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
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Criar a lista

        ArrayList<Livro> biblioteca = new ArrayList<>();

        System.out.println("--- Cadastro de Livros na Biblioteca ---");

        while (true) {
            System.out.print("\nDigite o título do livro (ou 'sair' para encerrar): ");
            String titulo = scanner.nextLine();

            // Verificar se o usuário quer parar o programa antes de pedir o resto dos dados

            if (titulo.equalsIgnoreCase("sair")) {
                break;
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

        scanner.close();

        // Exibir o relatório final de livros cadastrados após sair
        System.out.println("\n--- Livros Cadastrados na Biblioteca ---");
        if (biblioteca.isEmpty()) {
            System.out.println("Nenhum livro foi cadastrado.");
        } else {
            for (Livro livro : biblioteca) {
                System.out.println(livro);
            }
        }
    }
}

 