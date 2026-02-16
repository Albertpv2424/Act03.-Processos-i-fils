package Act03;
	
// Aquesta classe representa un fil que calcula
// UN sol element de la matriu resultat
	
public class MultipHilo implements Runnable {
	//Ref matrius originals
	private int[][] matriu1;
	private int[][] matriu2;
	private int filaResultat; //Posicio concreta que ha de calcular fil
	private int columnaResultat;
	private int valorCalculat;//Variable pel calcul
	
	// Constructor
	public MultipHilo(int[][] m1, int[][] m2, int fila, int columna) {
		//Assignem les rebudes i les guardem per a calcular
		this.matriu1 = m1;
		this.matriu2 = m2;
		this.filaResultat = fila;
		this.columnaResultat = columna;
		this.valorCalculat = 0;
	}
	
	// Mètode que executa el fil
	@Override
	public void run() {
		
		// Recorrem les columnes de la primera matriu
		// (que coincideixen amb les files de la segona)
		for (int k = 0; k < matriu1[0].length; k++) {
			
			valorCalculat += matriu1[filaResultat][k] *
					matriu2[k][columnaResultat];
		}
	}
	
	// Getter per obtenir el resultat calculat
	public int getValor() {
		return valorCalculat;
	}
}
