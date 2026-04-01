import java.util.Scanner;

public class Atv_01_ConsumoDeAgua {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Quanto de água você consumiu esse mês em m³ ?");
        int consumo = entrada.nextInt();

        double valor;

        if (consumo <= 10) {
            valor = 7.59;

        } else if (consumo <= 20) {
            valor = (consumo * 1.31);

        } else if (consumo <= 30) {
            valor = (consumo * 4.64);

        } else if (consumo <= 50) {
            valor = (consumo * 6.62);

        } else if (consumo > 50) {
            valor = (consumo * 7.31);


        } else {
            valor = (consumo * 7.31);
        }

        System.out.printf("O valor da sua conta este mês eh de R$ %.2f%n", valor);

    }
}