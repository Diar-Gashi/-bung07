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
		this.spiele=0;
		this.siege=0;
		this.unentschieden=0;
		this.niederlagen=0;
		this.tore=0;
		this.gegentore=0;
		this.punkte=0;
		
	
	}

	

	public int goaldiff() {
		return this.tore - this.gegentore;
	}

	
}
