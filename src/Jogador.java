import java.util.Random;
import java.util.Scanner;

public class Jogador {
    public String nome;
    public String classe;

    // Scanner e Random como atributos estáticos, pois são usados em métodos estáticos
    static Scanner sc = new Scanner(System.in);
    static Random sorteio = new Random();

    // Construtor: já cuida de pedir o nome e sortear a classe
    public Jogador() {
        this.nome = pedirNome();
        this.classe = sortearClasse();
    }

    // Método que pede o nome
    public String pedirNome() {
        System.out.println("Qual é o seu nome, bravo aventureiro?");
        return sc.nextLine();
    }

    // Método que sorteia a classe
    public String sortearClasse() {
        String[] classes = {"Mago", "Bárbaro", "Ladino", "Necromante", "Druida"};
        int indice = sorteio.nextInt(classes.length);
        return classes[indice];
    }

    // Método público que exibe os atributos do jogador
    public void exibirAtributos() {
        System.out.println(nome + ", sua classe é " + classe + "!");
        switch (classe) {
            case "Mago" -> System.out.println("Atributos: 10 de inteligência e 2 de força.");
            case "Bárbaro" -> System.out.println("Atributos: 10 de força e 2 de inteligência.");
            case "Ladino" -> System.out.println("Atributos: 6 de agilidade e 4 de força.");
            case "Necromante" -> System.out.println("Atributos: 9 de inteligência e 3 de vitalidade.");
            case "Druida" -> System.out.println("Atributos: 7 de inteligência e 5 de natureza.");
            default -> System.out.println("Classe desconhecida.");
        }
    }
}
