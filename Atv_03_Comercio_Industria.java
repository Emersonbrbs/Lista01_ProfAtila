import java.util.Scanner;

public class Atv_03_Comercio_Industria {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Quanto de água você consumiu esse mês em m³ ?");
        int consumo = entrada.nextInt();

        double valor;

        if (consumo <= 10) {
            valor = 44.95;

        } else if (consumo <= 20) {
            valor = (consumo * 8.75);

        } else if (consumo <= 50) {
            valor = (consumo * 16.76);

        } else if (consumo > 50) {
            valor = (consumo * 17.46);

        } else {
            valor = (consumo * 7.31);
        }

        System.out.printf("O valor da sua conta este mês eh de R$ %.2f%n", valor);

    }
}
    