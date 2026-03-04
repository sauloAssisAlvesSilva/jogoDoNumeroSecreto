import java.util.Scanner;
import java.util.Random;

public class AdivinheONumero {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Número secreto (entre 1 e 100)
        int numeroSecreto = random.nextInt(100) + 1;

        int chute;
        int tentativas = 0;

        // Pergunta o nome da pessoa
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        // Mensagem de boas-vindas
        System.out.println("Bem vindo, " + nome + " ao jogo do número secreto.");

        // Loop até a pessoa acertar
        do {
            System.out.print("Qual número você acha que é o número secreto? ");
            chute = scanner.nextInt();
            tentativas++;

            if (chute == numeroSecreto) {
                System.out.println("Você acertou! Parabéns!!");
                System.out.println("Você acertou o número secreto com " + tentativas + " tentativas.");
            } else {
                System.out.println("Você errou!");

                if (numeroSecreto > chute) {
                    System.out.println("O número secreto é maior.");
                } else {
                    System.out.println("O número secreto é menor.");
                }
            }

        } while (chute != numeroSecreto);

        scanner.close();
    }
}