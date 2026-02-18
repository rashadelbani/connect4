



public class Field  extends Thread{
    private Color[][] gameField;
    private int rows;
    private int columns;
    private int moves;

    public Field() {
        this.rows = 7;
        this.columns = 7;
        this.gameField = new Color[rows][columns];
        this.moves = 0;
    }



    public void initializeField() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                gameField[i][j] = Color.EMPTY;
            }
        }
    }

    /**
     * Platziert einen Stein in einen freien Platz
     * @param column Die ausgewählte Spalte, in der der Spielstein platziert werden soll.
     * @param player Der Spieler, dem der Spielstein gehört.
     */
    public void putStone(int column, Player player) {
        for (int i = rows - 1; i >= 0; i--) {
            if (gameField[i][column] == Color.EMPTY) {
                gameField[i][column] = player.getColor();
                moves++;
                break;
            }
        }
    }

    /**
     * Prüft, ob die ausgewälte Spalte gultig.
     * @param column Der audgewälte Spalte
     * @return  die gültige Spalte
     */
    private boolean isValid(int column) {
        return column < 7 && column >= 0;
    }

    public boolean checkWinConditions(Player player) {
        // Check rows
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 4; col++) {
                if (this.gameField[row][col] == player.getColor() &&
                        this.gameField[row][col + 1] == player.getColor() &&
                        this.gameField[row][col + 2] == player.getColor() &&
                        this.gameField[row][col + 3] == player.getColor()) {
                    return true;
                }
            }
        }

        // Check columns
        for (int col = 0; col < 7; col++) {
            for (int row = 0; row < 4; row++) {
                if (this.gameField[row][col] == player.getColor() &&
                        this.gameField[row + 1][col] == player.getColor() &&
                        this.gameField[row + 2][col] == player.getColor() &&
                        this.gameField[row + 3][col] == player.getColor()) {
                    return true;
                }
            }
        }


        //check diagonal left-up to bottom-right

        for (int i = 0; i < 4; i++) {
            if (checkWinConditionDiagonalLeft(i, i, player)) {
                return true;
            }
        }

        for (int i = 0; i < 3; i++) {
            if (checkWinConditionDiagonalLeft(i + 1, i, player) || checkWinConditionDiagonalLeft(i, i + 1, player)) {
                return true;
            }
        }
        for (int i = 0; i < 2; i++) {
            if (checkWinConditionDiagonalLeft(i + 2, i, player) || checkWinConditionDiagonalLeft(i, i + 2, player)) {
                return true;
            }
        }
        if (checkWinConditionDiagonalLeft(3, 0, player) || checkWinConditionDiagonalLeft(0, 3, player)) {
            return true;
        }
        /////////////////////////////////////
        //check diagonal right-up to bottom-left
        for (int i = 0; i < 4; i++) {
            if (checkWinConditionDiagonalRight(i, 6 - i, player)) {
                return true;
            }
        }

        for (int i = 0; i < 3; i++) {
            if (checkWinConditionDiagonalRight(i + 1, 6 - i, player) || checkWinConditionDiagonalRight(i, 5 - i, player)) {
                return true;
            }
        }
        for (int i = 0; i < 2; i++) {
            if (checkWinConditionDiagonalRight(i + 2, 6 - i, player) || checkWinConditionDiagonalRight(i, 4 - i, player)) {
                return true;
            }
        }
        if (checkWinConditionDiagonalRight(3, 6, player) || checkWinConditionDiagonalRight(0, 3, player)) {
            return true;
        }

        return false;
    }


    private boolean checkWinConditionDiagonalLeft(int startRow, int startColumn, Player player) {

        if (this.gameField[startRow][startColumn] == player.getColor() &&
                this.gameField[startRow + 1][startColumn + 1] == player.getColor() &&
                this.gameField[startRow + 2][startColumn + 2] == player.getColor() &&
                this.gameField[startRow + 3][startColumn + 3] == player.getColor()) {
            return true;
        } else {
            return false;
        }
    }

    private boolean checkWinConditionDiagonalRight(int startRow, int startColumn, Player player) {

        if (this.gameField[startRow][startColumn] == player.getColor() &&
                this.gameField[startRow + 1][startColumn - 1] == player.getColor() &&
                this.gameField[startRow + 2][startColumn - 2] == player.getColor() &&
                this.gameField[startRow + 3][startColumn - 3] == player.getColor()) {
            return true;
        } else {
            return false;
        }
    }


    public boolean isaAvailableColumn(int column) {
        if (isValid(column)) {
            return gameField[0][column] == Color.EMPTY;
        } else return false;
    }

    public boolean isDraw(){
        return moves == 49;
    }

    public Color[][] getGameField() {
        return gameField;
    }


    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }



    // Method to print the gameField
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("\n");
        result.append("   ");
        for (int i = 0; i < columns; i++) {
            result.append("[").append(i).append("] ");
        }
        result.append("\n");
        for (int i = 0; i < rows; i++) {
            result.append("[").append(i).append("]");
            for (int j = 0; j < columns; j++) {
                result.append("|");
                switch (gameField[i][j]) {
                    case EMPTY -> result.append(" ");
                    case RED -> result.append("R");
                    case BLUE -> result.append("B");
                }

            }
            result.append("|").append(" ");
            result.append("\n");
        }
        return result.toString();
    }
}
