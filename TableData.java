package task2;




public class TableData {

	String name;
	int spiele;
	int siege;
	int unentschieden;
	int niederlagen;
	int tore;
	int gegentore;
	int punkte;

	public TableData(String name) {
		this.name = name;
	
	}

	public TableData(String name, int goals, int owngoals) {
		super();
		this.name = name;
	}

	public int goaldiff() {
		return this.tore - this.gegentore;
	}

	
}
