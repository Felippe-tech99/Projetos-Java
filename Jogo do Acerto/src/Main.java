import java.util.Scanner;
import java.util.Random;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(50) + 1; // número gerado entre 1 e 100.
        int tentativas;
        int tentativasRestantes = 10;

        System.out.println("**********Bem-vindo ao jogo de acertar o número.*********");
        System.out.println("Tente advinhar o número entre 1 e 50.");
        System.out.println("Você possui tentativas " + tentativasRestantes + " para acertar o número.");

        while (tentativasRestantes > 0) {
            System.out.println("Digite seu palpite");
            tentativas = scanner.nextInt();

            if (tentativas == numeroSecreto) {
                System.out.println("Você acertou o número secreto");
                break;
            } else if (tentativas < numeroSecreto) {
                System.out.println("O número seceto é maior");
            } else {
                System.out.println("O número secreto é menor");
            }

            tentativasRestantes--;

            if (tentativasRestantes > 0) {
                System.out.println("Restam tentativas" + tentativasRestantes);
            } else {
                System.out.println("Fim de jogo");
                System.out.println("Esse é o número secreto" + numeroSecreto);
            }

        }
        scanner.close();

    }
}
