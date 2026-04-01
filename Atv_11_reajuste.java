import java.util.Scanner;

public class Atv_11_reajuste {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o salário do funcionário: ");
        double salario = scanner.nextDouble();

        double percentual;

        if (salario <= 1000) {
            percentual = 20;
        } else if (salario <= 1700) {
            percentual = 15;
        } else if (salario <= 2300) {
            percentual = 10;
        } else {
            percentual = 5;
        }

        double aumento = salario * (percentual / 100);
        double novoSalario = salario + aumento;

        System.out.println("\nSalário antes do reajuste: R$ " + salario);
        System.out.println("Percentual de aumento: " + percentual + "%");
        System.out.println("Valor do aumento: R$ " + aumento);
        System.out.println("Novo salário: R$ " + novoSalario);
    }
}