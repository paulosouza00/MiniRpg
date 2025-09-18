import java.util.Random;

import static java.lang.Thread.sleep;

public class Inimigo {
    static String nomeInimigo;

    static Random sorteio = new Random();

    public Inimigo() {
        this.nomeInimigo = sortearInimigo();
    }

    // método 5 - sorteando inimigos
    public static String sortearInimigo() {
        String[] inimigo = {"Troll da montanha", "Espectro amaldiçoado", "Lobisomem", "Vampiro superior"};
        int indice = sorteio.nextInt(inimigo.length);
        return inimigo[indice];
    }
    // método 6 - mostrando inimigo
    public void exibirInimigo() throws InterruptedException {
        System.out.println("Quem será seu inimigo?");
        System.out.println("Processando...");
        sleep(5000);
        System.out.println("Você enfrentará um "+nomeInimigo+"!");
    }
}
