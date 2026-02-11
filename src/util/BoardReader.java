package util;

import exceptions.WrongBoardFormat;
import res.constants.Constants;
import view.Printer;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class BoardReader {
    public static int[][] readBoard() {
        int[][] board = new int[8][8];
        try {
            Scanner scanner = new Scanner(new File(Constants.FILE_PATH_CHESSBOARD));
            int row = 0;
            while (scanner.hasNextLine()) {
                String[] lineEntries = scanner.nextLine().split(",");

                for(int col = 0; col < lineEntries.length; col++) {
                    try {
                        board[row][col] = Integer.parseInt(lineEntries[col]);
                    } catch(WrongBoardFormat e) {
                        new Printer().print(e.getMessage());
                    }
                }

                row++;
            }
            if(row != 8) {
                throw new WrongBoardFormat("Not enough rows in Board!");
            }
        }
        catch (IOException e) {
            /*Falls eine IOException auftreten sollte (zum Beispiel, wenn das File nicht existiert),
            wird diese in der Konsole angezeigt.*/
            new Printer().print(e.getMessage());
        }
        return board;
    }
}
