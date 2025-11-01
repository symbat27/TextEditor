import java.io.FileWriter;
import java.io.IOException;
import java.awt.Desktop;
import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TextEditor editor = new TextEditor();
        Observer observer1 = new TextEditorObserver("Observer 1");
        Observer observer2 = new TextEditorObserver("Observer 2");
        editor.addObserver(observer1);
        editor.addObserver(observer2);

        System.out.println("Enter yor text:");
        String userInput = scanner.nextLine();
        editor.editText(userInput);

        System.out.println("Choose an option: ");
        System.out.println("1. Bold");
        System.out.println("2. Italic");
        System.out.println("3. Underline");
        int choice = scanner.nextInt();

        TextFormatStrategy strategy;

        switch (choice) {
            case 1:
                strategy = TextFormatStrategyFactory.getStrategy("bold");
                break;
            case 2:
                strategy = TextFormatStrategyFactory.getStrategy("italic");
                break;
            case 3:
                strategy = TextFormatStrategyFactory.getStrategy("underline");
                break;
            default:
                System.out.println("Invalid choice. Defaulting to Bold.");
                strategy = TextFormatStrategyFactory.getStrategy("bold");
        }

        editor.setTextFormatStrategy(strategy);
        editor.applyFormatting();

        String htmlContent = "<html><body style='font-family: Arial; font-size: 20px;'>" +
                editor.getText() +
                "</body></html>";

        File file = new File("output.html");

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(htmlContent);
            System.out.println("\n Text saved in output.html");

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(file.toURI());
                System.out.println("File opened in browser!");
            } else {
                System.out.println("Desktop opening not supported on this system.");
            }

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }

        scanner.close();
    }
}

