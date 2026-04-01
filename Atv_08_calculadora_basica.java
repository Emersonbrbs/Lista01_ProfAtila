import java.util.Scanner;

public class Atv_08_calculadora_basica {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double n1 = entrada.nextDouble();

        System.out.print("Digite o segundo número: ");
        double n2 = entrada.nextDouble();

        System.out.println("\n=== CALCULADORA ===");
        System.out.println("1 - Adição");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.println("5 - Potência");
        System.out.println("6 - Raiz quadrada");
        System.out.println("7 - Número par");
        System.out.println("8 - Número ímpar");
        System.out.print("Escolha uma opção: ");

        int opcao = entrada.nextInt();

        if (opcao == 1) {
            System.out.println("Resultado: " + (n1 + n2));

        } else if (opcao == 2) {
            System.out.println("Resultado: " + (n1 - n2));

        } else if (opcao == 3) {
            System.out.println("Resultado: " + (n1 * n2));

        } else if (opcao == 4) {
            if (n2 != 0) {
                System.out.println("Resultado: " + (n1 / n2));
            } else {
                System.out.println("Erro: divisão por zero!");
            }

        } else if (opcao == 5) {
            System.out.println("Resultado: " + Math.pow(n1, n2));

        } else if (opcao == 6) {
            System.out.println("Raiz de n1: " + Math.sqrt(n1));
            System.out.println("Raiz de n2: " + Math.sqrt(n2));

        } else if (opcao == 7) {
            if (n1 % 2 == 0) {
                System.out.println("n1 é par");
            } else {
                System.out.println("n1 não é par");
            }

        } else if (opcao == 8) {
            if (n1 % 2 != 0) {
                System.out.println("n1 é ímpar");
            } else {
                System.out.println("n1 não é ímpar");
            }

        } else {
            System.out.println("Opção inválida!!!");
        }

        System.out.println("Fim do programa!");
    }
}