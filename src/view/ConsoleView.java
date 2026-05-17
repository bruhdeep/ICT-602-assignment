package view;

import java.util.Scanner;

public class ConsoleView {

    private Scanner scanner = new Scanner(System.in);

    public int getIntInput(String message) {
        System.out.print(message);
        return scanner.nextInt();
    }

    public String getStringInput(String message) {
        System.out.print(message);
        return scanner.next();
    }
}