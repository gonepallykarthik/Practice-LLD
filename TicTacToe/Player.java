import java.util.HashMap;
import java.util.Map;

public class Player {

	private String name;
	private String email;
	// for now we are using char for representing the symbol
	// but we define this as seperate entity and add more features to it (Symbol class)
	private char symbol;

	private Map<Integer,Integer> rowMap;
	private Map<Integer, Integer> colMap;
	private int diagnolCnt;
	private int antiDiagnolCnt;
	
	public Player(String name, String email, char symbol) {
	    this.name = name;
		this.email = email;
		this.symbol = symbol;
		this.rowMap = new HashMap<>();
		this.colMap = new HashMap<>();
		this.diagnolCnt = 0;
		this.antiDiagnolCnt = 0;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public char getSymbol() {
		return symbol;
	}
	public void setSymbol(char symbol) {
		this.symbol = symbol;
	}

	public Map<Integer, Integer> getRowMap() {
		return rowMap;
	}

	public void setRowMap(Map<Integer, Integer> rowMap) {
		this.rowMap = rowMap;
	}

	public Map<Integer, Integer> getColMap() {
		return colMap;
	}

	public void setColMap(Map<Integer, Integer> colMap) {
		this.colMap = colMap;
	}

	public int getDiagnolCnt() {
		return diagnolCnt;
	}

	public void setDiagnolCnt(int diagnolCnt) {
		this.diagnolCnt = diagnolCnt;
	}

	public int getAntiDiagnolCnt() {
		return antiDiagnolCnt;
	}

	public void setAntiDiagnolCnt(int antiDiagnolCnt) {
		this.antiDiagnolCnt = antiDiagnolCnt;
	}
	
}