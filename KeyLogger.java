import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class KeyLogger {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            FileWriter writer = new FileWriter("keystrokes.txt", true);

            System.out.println("Start typing (type 'exit' to stop):");

            while (true) {
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("exit")) {
                    break;
                }

                writer.write(input + "\n");
                writer.flush();
            }

            writer.close();
            System.out.println("Keystrokes saved to keystrokes.txt");

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }

        scanner.close();
    }
}
