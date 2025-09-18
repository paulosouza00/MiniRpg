//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Metodos.apresentarJogo(); // chamando este metodo

        Jogador jogador = new Jogador();
        Inimigo inimigo = new Inimigo();

        System.out.println("Processando...");
        Thread.sleep(3000);

        jogador.exibirAtributos();

        System.out.println("Processando...");
        Thread.sleep(3000);

        inimigo.exibirInimigo();
    }
}