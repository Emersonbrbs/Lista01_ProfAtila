import java.util.Scanner;

public class Atv_02_Residencia_Normal {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Quanto de água você consumiu esse mês em m³ ?");
        int consumo = entrada.nextInt();

        double valor;

        if (consumo <= 10) {
            valor = 22.38;

        } else if (consumo <= 20) {
            valor = (consumo * 3.50);

        } else if (consumo <= 50) {
            valor = (consumo * 8.75);

        } else if (consumo > 50) {
            valor = (consumo * 9.64);

        } else {
            valor = (consumo * 7.31);
        }

        System.out.printf("O valor da sua conta este mês eh de R$ %.2f%n", valor);

    }
}
    