public class Board {

    private int dimension;
    private Cell[][] cell; // composition relation where board has a cell 

    public Board(int dimension) {
        this.dimension = dimension;
        this.cell = new Cell[dimension][dimension];
    }

    public Cell[][] getCell() {
		return cell;
	}

	public void setCell(Cell[][] cell) {
		this.cell = cell;
	}

	public int getDimension() {
        return dimension;
    }

    public void setDimension(int dimension) {
        this.dimension = dimension;
    }

    public void displayBoard() {
        // board display logic ....
        System.out.println("display the board logic goes here...");
    }
    
}
