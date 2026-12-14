import java.util.Arrays;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        System.out.println("Bem-vindo ao Hotel Mors");

        Scanner input = new Scanner(System.in);
        Hotel hotel = new Hotel();
        MenuPrincipal menu = new MenuPrincipal(input, hotel);

        menu.iniciar();

        input.close();
    }
}
