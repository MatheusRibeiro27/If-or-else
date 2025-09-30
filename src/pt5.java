import java.util.Scanner;

public class pt5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, duracao;

        System.out.println("Informe a hora inicial do jogo: ");

        a = sc.nextInt();
        b = sc.nextInt();



         if ( a < b  ) {
             duracao = a - b;
         }
         else {
             duracao = 24 - a + b;
         }
        System.out.println("O JOGO DUROU " + duracao + " HORAS" );






















        sc.close();
    }

}

