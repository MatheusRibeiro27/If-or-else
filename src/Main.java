import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double horas;

        System.out.println("Quantas horas ");
        horas = sc.nextDouble();

        if(horas<12 ) {
            System.out.println("Bom dia ");
        }
        else if (horas < 18) {
            System.out.println("Boa tarde ");
            }
            else {
                System.out.println("Boa noite ");
            }











        sc.close();

        }
    }
