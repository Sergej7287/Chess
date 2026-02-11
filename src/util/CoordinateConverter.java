package util;

import model.piece.coordinates.BoardCoordinate;
import model.piece.coordinates.ChessCoordinate;
import res.constants.Constants;

import java.util.HashMap;

public class CoordinateConverter {
    private final HashMap<String, Integer> rowDictionary;
    private final HashMap<String, Integer> colDicitionary;

    public CoordinateConverter() {
        this.rowDictionary = new HashMap<>();
        this.colDicitionary = new HashMap<>();

        init();
    }

    public void init() {
        String[] chessRows = new String[]{"8","7","6","5","4","3","2","1"};
        int[] boardRows = new int[]{0,1,2,3,4,5,6,7};

        String[] chessCols = new String[]{"a","b","c","d","e","f","g","h"};
        int[] boardCols = new int[]{0,1,2,3,4,5,6,7};

        for(int i = 0; i < Constants.DICTIONARY_LENGTH; i++) {
            this.rowDictionary.put(chessRows[i], boardRows[i]);
            this.colDicitionary.put(chessCols[i], boardCols[i]);
        }
    }

    public BoardCoordinate convertChessToBoardCoordinate(ChessCoordinate chessCoordinate) {
        return new BoardCoordinate(new int[]{this.rowDictionary.get(chessCoordinate.getRow()), this.colDicitionary.get(chessCoordinate.getCol())});
    }

    public ChessCoordinate convertBoardToChessCoordinate(BoardCoordinate boardCoordinate) {
        String row = null;
        String col = null;

        for(String key : this.rowDictionary.keySet()) {
            if(this.rowDictionary.get(key).equals(boardCoordinate.getRow())) {
                row = key;
            }
        }

        for(String key : this.colDicitionary.keySet()) {
            if(this.colDicitionary.get(key).equals(boardCoordinate.getCol())) {
                col = key;
            }
        }

        return new ChessCoordinate((new String[]{row, col}));
    }
}
