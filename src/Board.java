public class Board {

    int size;
    String[][] board;

    public Board(int size) {
        this.size = size;
        this.board = new String[size][size];
        fillBoard();
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void fillBoard() {
        for (int row = 0; row < board[0].length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                board[row][col] = "-";
            }
        }
    }

    public void randomTwo() {

        boolean validSpot = false;

        while (!hasLost() && !validSpot) {
            double rand = Math.round(Math.random() * 15);
            int location = (int) rand;

            int row = location % 4;
            int col = location / 4;

            if (board[row][col] == "-") {
                board[row][col] = "2";
                validSpot = true;
            }
        }
    }

    public boolean hasLost() {
        int count = 0;
        for (int row = 0; row < board[0].length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (board[row][col] != "-") {
                    count++;
                }
            }
        }
        return count == 16;
    }

    public void move(String move) {
        // System.out.println(move);
        switch (move.toLowerCase()) {
            case "up", "u" -> {
                // System.out.println("up");
                for (int amount = 0; amount < 3; amount++) {
                    for (int i = 1; i < board[0].length; i++) {
                        for (int j = 0; j < board[0].length; j++) {
                            // System.out.println("did we make it here");
                            if (board[i][j].equals(board[i - 1][j]) && board[i][j] != "-") {
                                board[i - 1][j] = Integer.toString(Integer.parseInt(board[i][j]) * 2);
                                board[i][j] = "-";
                            }
                            if (board[i - 1][j] == "-") {
                                board[i - 1][j] = board[i][j];
                                board[i][j] = "-";
                            }
                        }
                    }
                }
            }
            case "down", "d" -> {
                for (int amount = 0; amount < 3; amount++) {
                    for (int i = 0; i < board[0].length - 1; i++) {
                        for (int j = 0; j < board[0].length; j++) {
                            if (board[i][j].equals(board[i + 1][j]) && board[i][j] != "-") {
                                board[i + 1][j] = Integer.toString(Integer.parseInt(board[i][j]) * 2);
                                board[i][j] = "-";
                            }
                            if (board[i + 1][j] == "-") {
                                board[i + 1][j] = board[i][j];
                                board[i][j] = "-";
                            }
                        }
                    }
                }
            }
            case "left", "l" -> {
                for (int amount = 0; amount < 3; amount++) {
                    for (int i = 0; i < board[0].length; i++) {
                        for (int j = 1; j < board[0].length; j++) {
                            if (board[i][j].equals(board[i][j - 1]) && board[i][j] != "-") {
                                board[i][j - 1] = Integer.toString(Integer.parseInt(board[i][j]) * 2);
                                board[i][j] = "-";
                            }
                            if (board[i][j - 1] == "-") {
                                board[i][j - 1] = board[i][j];
                                board[i][j] = "-";
                            }
                        }
                    }
                }
            }
            case "right", "r" -> {
                for (int amount = 0; amount < 3; amount++) {
                    for (int i = 0; i < board[0].length; i++) {
                        for (int j = 0; j < board[0].length - 1; j++) {
                            if (board[i][j].equals(board[i][j + 1]) && board[i][j] != "-") {
                                board[i][j + 1] = Integer.toString(Integer.parseInt(board[i][j]) * 2);
                                board[i][j] = "-";
                            }
                            if (board[i][j + 1] == "-") {
                                board[i][j + 1] = board[i][j];
                                board[i][j] = "-";
                            }
                            // System.out.println("Here?");
                        }
                    }
                }
            }
        }
    }

    public int calculateFinalScore() {
        int total = 0;
        for (int i = 0; i < board[0].length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                total += Integer.parseInt(board[i][j]);
            }
        }
        return total;
    }

    public static String formatString(String text) {
        if (text == null) {
            return text;
        }
        if (text == "-") {
            return "----";
        }
        switch (text.length()) {
            case 1 -> {
                return "000" + text;
            }
            case 2 -> {
                return "00" + text;
            }
            case 3 -> {
                return "0" + text;
            }
        }
        return text;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String temp = "";
        for (String[] r : board) {
            for (String s : r) {
                sb.append("[" + formatString(s) + "]");
            }
            sb.append(temp);
            sb.append("\n");
        }
        return sb.toString();
    }
}
