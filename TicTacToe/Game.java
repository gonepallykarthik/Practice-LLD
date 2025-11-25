import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// right now bots are not included in this game
// bots are further extensibility

public class Game {

    private Board board;
    private List<Player> players;
    // for now I'm using the toggler because it only supports 2 player
    // so we can use toggler to differentiate b/w two players turn.
    private boolean turnToggler;
    private String winner;

    public Game(int dimension) {
        this.board = new Board(dimension);
        this.players = new ArrayList<>();
        this.turnToggler = true; // true meaning that 1st player's turn
        this.winner = null; // no winner right now
    }

    // main logic (making a move) ....
    public boolean makeMove(int row, int col, Player player) {
        if (winner != null) return false;

        char playerSymbol = player.getSymbol();
        // mark that particular row and columns as OCCUPIED even before that first check whether that cell is empty
        Cell[][] cell = this.board.getCell();
        Cell individualCell = cell[row][col];
        if (
            individualCell.getCellStatus().equals(CellStatus.OCCUPIED) ||
            individualCell.getCellStatus().equals(CellStatus.BLOCKED)
        ) {
            System.out.println(
                "Cell you selected is already occupied or blocked, Please try again"
            );
            return false;
        }

        // If the cell is not blocked then mark the cell has occupied
        individualCell.setSymbol(playerSymbol);
        individualCell.setCellStatus(CellStatus.OCCUPIED);
        // now update the moves for that particular player
        Map<Integer, Integer> playerRowMap = player.getRowMap();
        Map<Integer, Integer> playerColMap = player.getColMap();
        int diagnolCnt = player.getDiagnolCnt();
        int antiDiagnolCnt = player.getAntiDiagnolCnt();

        playerRowMap.put(row, playerRowMap.getOrDefault(row, 0) + 1);
        playerColMap.put(col, playerColMap.getOrDefault(col, 0) + 1);

        if (row == col) {
            // updating the diagnol count (0,0) (1,1) (2,2) ....
            diagnolCnt += 1;
            player.setDiagnolCnt(diagnolCnt);
        }

        if (row + col == this.board.getDimension() - 1) {
            antiDiagnolCnt += 1;
            player.setAntiDiagnolCnt(antiDiagnolCnt);
        }

        // check for winner
        if (
            playerRowMap.get(row) == this.board.getDimension() ||
            playerColMap.get(col) == this.board.getDimension() ||
            diagnolCnt == this.board.getDimension() ||
            antiDiagnolCnt == this.board.getDimension()
        ) {
            System.out.println(player.getName() + " 's " + " wins the game! ");
            this.winner = player.getName();
        }

        System.out.println(
            player.getName() + " made the move on " + row + " " + col
        );

        // after making the player move toggle to next player (this is just a 2 player support tictactoe game)
        this.turnToggler = !this.turnToggler;
        return true;
    }

    // Getters and setters
    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public boolean isTurnToggler() {
        return turnToggler;
    }

    public void setTurnToggler(boolean turnToggler) {
        this.turnToggler = turnToggler;
    }
}
