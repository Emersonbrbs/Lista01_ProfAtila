import java.util.Scanner;

public class Atv_10_turno_estuda
{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá aluno!");
        System.out.println("Digite a letra conforme seu periodo de aula: M-Matutino, V-Vespertino ou N- Noturno: ");
        char resp = scanner.nextLine().charAt(0);

        String periodo;

        if (resp == 'M'  || resp == 'm' ) {
            periodo = "Matutino";

        }else if (resp == 'V' || resp == 'v' ){
            periodo = "Vespertino";

        }else if (resp == 'N' || resp == 'n' ){
            periodo = "Noturno";
        }else {
            periodo = "inválido";
        }


        System.out.println("Ok, então o seu periodo de aula é " + periodo);


    }


}    
        
        
        
        
        
        
        
        
        
        
    