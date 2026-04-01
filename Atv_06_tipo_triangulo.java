import java.util.Scanner;

public class Atv_06_tipo_triangulo {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro lado: ");
        double L1 = entrada.nextDouble();

        System.out.print("Digite o segundo lado: ");
        double L2 = entrada.nextDouble();

        System.out.print("Digite o terceiro lado: ");
        double L3 = entrada.nextDouble();

        String classificacao;



        // VERIFICA SE É UM TRIÂNGULO
//-----------------------------------------------------------------------------------------
        if ((L1 + L2 > L3) && (L2 + L3 > L1) && (L3 + L1 > L2)) {


            // DETERMINA O TIPO DO TRIÂNGULO
            //-------------------------------------------------------------------
            if (L1 == L2 && L2 == L3) {
                classificacao = "triângulo equilátero";

            } else if (L1 == L2 || L2 == L3 || L3 == L1) {
                classificacao = "triângulo isósceles";

            } else {
                classificacao = "triângulo escaleno";
                //-------------------------------------------------------------------

            }   // EXIBE O TIPO DO TRIÂNGULO
            //------------------------------------------------------------------
            System.out.println("Esses valores formam um " + classificacao);
            //------------------------------------------------------------------
        } else {
            System.out.println("Esses valores não formam um triângulo.");
//-----------------------------------------------------------------------------------------
        }
    }
}