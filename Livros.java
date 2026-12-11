import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Livros {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    static class Livro {
        String titulo;
        String autor;
        int ano;
        boolean disponivel = true;
        Livro(String titulo, String autor, int ano) {
            this.titulo = titulo;
            this.autor = autor;
            this.ano = ano;
        }
        @Override
        public String toString() {
            return "\"" + titulo + "\" - " + autor + " (" + ano + ")";
        }
    }
    static class Registro {
        String tipo; 
        String titulo;
        String usuario; // null na devolução
        LocalDate data;
        Registro(String tipo, String titulo, String usuario, LocalDate data) {
            this.tipo = tipo;
            this.titulo = titulo;
            this.usuario = usuario;
            this.data = data;
        }
        @Override
        public String toString() {
            String quem = (usuario != null) ? " | Usuário: " + usuario : "";
            return data.format(FORMATO) + " | " + tipo + " | \"" + titulo + "\"" + quem;
        }
    }
    private static final ArrayList<Livro> acervo = new ArrayList<>();
    private static final ArrayList<Registro> historico = new ArrayList<>();
    public static void bubbleSort(ArrayList<Livro> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            boolean trocou = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (lista.get(j).titulo.compareToIgnoreCase(lista.get(j + 1).titulo) > 0) {
                    Livro temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                    trocou = true;
                }
            }
            if (!trocou) {
                break; // já está ordenada
            }
        }
    }
    private static Livro buscar(String titulo) {
        for (Livro l : acervo) {
            if (l.titulo.equalsIgnoreCase(titulo)) {
                return l;
            }
        }
        return null;
    }
    public static void cadastrarLivro(String titulo, String autor, int ano) {
        if (buscar(titulo) != null) {
            System.out.println("Já existe um livro cadastrado com esse título.");
            return;
        }
        acervo.add(new Livro(titulo, autor, ano));
        bubbleSort(acervo); // mantém o acervo sempre organizado por título
        System.out.println("Livro cadastrado com sucesso!");
    }
    public static void emprestarLivro(String titulo, String usuario) {
        Livro livro = buscar(titulo);
        if (livro == null) {
            System.out.println("Livro não encontrado.");
        } else if (!livro.disponivel) {
            System.out.println("Este livro já está emprestado.");
        } else {
            livro.disponivel = false;
            Registro r = new Registro("EMPRESTIMO", livro.titulo, usuario, LocalDate.now());
            historico.add(r);
            System.out.println("Empréstimo registrado: " + r);
        }
    }
    public static void devolverLivro(String titulo) {
        Livro livro = buscar(titulo);
        if (livro == null) {
            System.out.println("Livro não encontrado.");
        } else if (livro.disponivel) {
            System.out.println("Este livro não está emprestado.");
        } else {
            livro.disponivel = true;
            Registro r = new Registro("DEVOLUCAO", livro.titulo, null, LocalDate.now());
            historico.add(r);
            System.out.println("Devolução registrada: " + r);
        }
    }
    public static void listarLivros(boolean disponiveis) {
        String nome = disponiveis ? "disponíveis" : "emprestados";
        System.out.println("\n--- Livros " + nome + " (ordem alfabética) ---");
        int cont = 0;
        for (Livro l : acervo) { // acervo já está ordenado
            if (l.disponivel == disponiveis) {
                System.out.println((++cont) + ". " + l);
            }
        }
        if (cont == 0) {
            System.out.println("Nenhum livro " + nome + ".");
        }
    }
    public static void listarHistorico() {
        System.out.println("\n--- Histórico de empréstimos e devoluções ---");
        if (historico.isEmpty()) {
            System.out.println("Nenhum registro.");
        }
        for (Registro r : historico) {
            System.out.println(r);
        }
    }
    private static int lerInteiro(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String linha = sc.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número inteiro.");
            }
        }
    }
    private static String lerTexto(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String linha = sc.nextLine().trim();
            if (!linha.isEmpty()) {
                return linha;
            }
            System.out.println("Este campo não pode ficar vazio.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Emprestar livro");
            System.out.println("3 - Devolver livro");
            System.out.println("4 - Listar livros disponíveis");
            System.out.println("5 - Listar livros emprestados");
            System.out.println("6 - Ver histórico");
            System.out.println("0 - Sair");
            opcao = lerInteiro(sc, "Escolha uma opção: ");
            switch (opcao) {
                case 1:
                    String titulo = lerTexto(sc, "Título: ");
                    String autor = lerTexto(sc, "Autor: ");
                    int ano = lerInteiro(sc, "Ano de publicação: ");
                    cadastrarLivro(titulo, autor, ano);
                    break;
                case 2:
                    String tEmp = lerTexto(sc, "Título do livro: ");
                    String usuario = lerTexto(sc, "Nome do usuário: ");
                    emprestarLivro(tEmp, usuario);
                    break;
                case 3:
                    devolverLivro(lerTexto(sc, "Título do livro: "));
                    break;
                case 4:
                    listarLivros(true);
                    break;
                case 5:
                    listarLivros(false);
                    break;
                case 6:
                    listarHistorico();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        sc.close();
    }
}

 
