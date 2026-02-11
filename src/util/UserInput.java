package util;

import res.constants.Strings;
import view.Printer;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInput {
    private final Printer printer;
    private final Scanner scanner;

    public UserInput() {
        this.printer = new Printer();
        this.scanner = new Scanner(System.in);
    }

    public String getUserInput(ArrayList<String> allowedInputs, String wrongInputText) {
        while(true) {
            String userInput = getStringFromUser();

            if(allowedInputs == null || wrongInputText == null) {
                return userInput;
            }

            if(allowedInputs.contains(userInput.toLowerCase())) {
                return userInput.toLowerCase();
            } else {
                this.printer.print(wrongInputText);
            }
        }
    }

    private String getStringFromUser() {
        String userInput;
        do {
            try {
                userInput = String.valueOf(this.scanner.nextLine());
                break;
            } catch(InputMismatchException e) {
                this.printer.print(Strings.GENERIC_WRONG_INPUT);
            }
        } while(true);

        return userInput;
    }
}
