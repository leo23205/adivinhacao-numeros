import java.util.Random;
import java.util.Scanner;

public class adivinhacao {
    public static void main(String [] args){
        Scanner numero = new Scanner(System.in);
        int numero_gerado = new Random().nextInt(100);
        int tentativas = 0;
        int numero_digitado = 0;

        while (tentativas < 5 ){
            System.out.println("Digite um numero de 0 a 100");
            numero_digitado = numero.nextInt();
            tentativas++;

            if (numero_digitado == numero_digitado) {
                System.out.println("Você acertou o número em " + tentativas + " tentativas!");
                break;
            } else if (numero_digitado < numero_gerado) {
                System.out.println("O número digitado é menor que o número gerado.");
            } else {
                System.out.println("O numero digitado e maior que o número gerado");

            }
        }

        if (tentativas == 5 && numero_digitado != numero_gerado) {
            System.out.println("Você nao conseguiu acertar o numero em 5 tentativas. O numero era :  " + numero_gerado);
        }

    }
}

