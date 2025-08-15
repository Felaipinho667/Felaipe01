package aula03;

import java.util.Scanner;

public class exemplo5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nomeAluno;
        double nota01 = 0, nota02 = 0;
        System.out.print("\n\nBom dia Usuario, digite seu nome: ");
        nomeAluno = input.nextLine();
        System.out.print("Digite sua primeira nota por favor: ");
        nota01 = input.nextDouble();
        System.out.print("Agora digite a sua segunda nota: ");
        nota02 = input.nextDouble();
        double media = (nota01 + nota02) / 2;
        System.out.println("Sua Média é: " + media);
        if (media == 6) {
            System.out.println("\5\5\5Passou raspando em pcr\5\5\5");
        } else if (media >= 6.5) {
            System.out.println("\3\3\3\3Você passou bem passado em amigo(a)\3\3\3\3");
        } else {
            System.out.println("Reprovou, chora mais vai");
        }
    }

}
