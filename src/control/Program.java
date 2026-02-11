package control;

import res.constants.Strings;
import util.UserInput;
import view.Printer;

public class Program {
    private final Printer printer;
    private final UserInput input;

    public Program() {
        this.printer = new Printer();
        this.input = new UserInput();
    }

    public void start() {
        greetUser();

        this.printer.printSeparation();

        loop();

        this.printer.printSeparation();

        sayGoodbye();
    }

    private void greetUser() {
        this.printer.print(Strings.CHESS_FONT);
        this.printer.printEmptyLine();
        this.printer.print(Strings.PROCEED_TEXT);
        this.input.getUserInput(null, null);
    }

    private void loop() {
        this.printer.print("Was wollen Sie tun?");
        this.printer.printEmptyLine();
        this.printer.print("""
                (1) Schach spielen gegen den Computer!
                (2) Schach spielen gegen einen Freund!
                (3) Eine Position laden!
                (e) Exit""");

    }

    private void sayGoodbye() {
        this.printer.print(Strings.GOODBYE_TEXT);
    }
}
