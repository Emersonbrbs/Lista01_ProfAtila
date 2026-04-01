import java.util.Scanner;

public class Atv_12_situacao_escolar {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Entrada das notas
        System.out.print("Digite a 1ª nota: ");
        double n1 = scanner.nextDouble();

        System.out.print("Digite a 2ª nota: ");
        double n2 = scanner.nextDouble();

        System.out.print("Digite a 3ª nota: ");
        double n3 = scanner.nextDouble();

        System.out.print("Digite a 4ª nota: ");
        double n4 = scanner.nextDouble();

        // Cálculo da média
        double media = (n1 + n2 + n3 + n4) / 4;

        String conceito;

        // Definição do conceito
        if (media >= 9.0 && media <= 10.0) {
            conceito = "A";
        } else if (media >= 7.5) {
            conceito = "B";
        } else if (media >= 6.0) {
            conceito = "C";
        } else if (media >= 4.0) {
            conceito = "D";
        } else {
            conceito = "E";
        }

        // Situação
        String situacao;

        if (conceito == "A" || conceito == "B" || conceito == "C") {
            situacao = "APROVADO";
        } else {
            situacao = "REPROVADO";
        }

        // Saída
        System.out.println("\nNotas: " + n1 + ", " + n2 + ", " + n3 + ", " + n4);
        System.out.println("Média: " + media);
        System.out.println("Conceito: " + conceito);
        System.out.println("Situação: " + situacao);
    }
}