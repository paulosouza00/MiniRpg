import java.util.Random;
import java.util.Scanner;

public class Metodos {
    static Random sorteio = new Random();
    static Scanner sc = new Scanner(System.in);

    // método 1 - introdução do jogo
    public static void apresentarJogo() {
        System.out.println("Aventura Java");
        System.out.println("Vamos descobrir qual será a sua classe, viajante.");
        System.out.println("Presione ENTER para começar.");
        sc.nextLine();
    }
}
