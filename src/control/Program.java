package control;

import res.constants.Strings;
import view.Printer;

public class Program {
    private Printer printer;

    public Program() {
        this.printer = new Printer();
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
    }

    private void loop() {

    }

    private void sayGoodbye() {
        this.printer.print(Strings.GOODBYE_TEXT);
    }
}
