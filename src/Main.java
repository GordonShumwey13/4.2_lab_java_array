import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        run();
    }

    private static void run() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Введи двійкове число: ");
        String binary = sc.nextLine();

        try {

            NumberSystemConverter converter =
                    new NumberSystemConverter(binary);

            double result = converter.convert();

            System.out.println("В десятковій системі: " + result);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }
}
