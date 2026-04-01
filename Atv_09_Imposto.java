import java.util.Scanner;

public class Atv_09_Imposto {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o salário bruto: R$ ");
        double salario = scanner.nextDouble();

        // ===== INSS (2023 - simplificado) =====
        double inss;

        if (salario <= 1320) {
            inss = salario * 0.075;
        } else if (salario <= 2571.29) {
            inss = salario * 0.09;
        } else if (salario <= 3856.94) {
            inss = salario * 0.12;
        } else if (salario <= 7507.49) {
            inss = salario * 0.14;
        } else {
            inss = 7507.49 * 0.14; // teto simplificado
        }

        double salarioComDescontoINSS = salario - inss;

        // ===== IRRF (2023) =====
        double irrf;

        if (salarioComDescontoINSS <= 2112) {
            irrf = 0;
        } else if (salarioComDescontoINSS <= 2826.65) {
            irrf = salarioComDescontoINSS * 0.075;
        } else if (salarioComDescontoINSS <= 3751.05) {
            irrf = salarioComDescontoINSS * 0.15;
        } else if (salarioComDescontoINSS <= 4664.68) {
            irrf = salarioComDescontoINSS * 0.225;
        } else {
            irrf = salarioComDescontoINSS * 0.275;
        }

        double salarioLiquido = salario - inss - irrf;

        // ===== Saída =====
        System.out.println("\nSalário bruto: R$ " + salario);
        System.out.println("Desconto INSS: R$ " + inss);
        System.out.println("Desconto IRRF: R$ " + irrf);
        System.out.println("Salário líquido: R$ " + salarioLiquido);
    }
}