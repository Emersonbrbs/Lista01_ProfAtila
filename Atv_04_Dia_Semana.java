import java.util.Scanner;

public class Atv_04_Dia_Semana {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um número de 1 a 7: ");
        int numero = entrada.nextInt();

        String dia;

        if (numero == 1) {
            dia = "Domingo";

        } else if (numero == 2) {
            dia = "Segunda";

        } else if (numero == 3) {
            dia = "Terça";

        } else if (numero == 4) {
            dia = "Quarta";

        } else if (numero == 5) {
            dia = "Quinta";

        } else if (numero == 6) {
            dia = "Sexta";

        } else if (numero == 7) {
            dia = "Sábado";

        } else {
            dia = "Opção inválido";

        }

        System.out.println("Dia da semana: " + dia);
    }
}