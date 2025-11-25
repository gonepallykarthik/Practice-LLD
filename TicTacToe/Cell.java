public class Cell {

	private int row;
	private int col;
	private CellStatus cellStatus;
	private char symbol;
	
	public char getSymbol() {
		return symbol;
	}
	public void setSymbol(char symbol) {
		this.symbol = symbol;
	}
	public int getRow() {
		return row;
	}
	public void setRow(int row) {
		this.row = row;
	}
	public int getCol() {
		return col;
	}
	public void setCol(int col) {
		this.col = col;
	}
	public CellStatus getCellStatus() {
		return cellStatus;
	}
	public void setCellStatus(CellStatus cellStatus) {
		this.cellStatus = cellStatus;
	}
	
	

}