package Act03;

import java.util.Scanner;
import java.io.*;

public class MultipPpal {

	public static void main(String[] args) {

		// Comprovem que s'han passat exactament 4 arguments
	if (args.length != 4) {
		System.out.println("Error: Has d'introduir 4 paràmetres (filesA columnesA filesB columnesB)");
		return;
	}

	try (Scanner teclat = new Scanner(System.in)) {

		// Llegim dimensions des dels arguments del programa
		int filesA = Integer.parseInt(args[0]);
		int columnesA = Integer.parseInt(args[1]);
		int filesB = Integer.parseInt(args[2]);
		int columnesB = Integer.parseInt(args[3]);

		System.out.println(" PROGRAMA MULTIPLICACIÓ DE MATRIUS ");

		// Validació rang (1-20)
		if (filesA < 1 || filesA > 20 || columnesA < 1 || columnesA > 20 || filesB < 1 || filesB > 20
				|| columnesB < 1 || columnesB > 20) {

			System.out.println("Error: Les dimensions han d'estar entre 1 i 20.");
			return;
		}

		// Validació compatibilitat multiplicació
		if (columnesA != filesB) {
			System.out.println("Error: Les columnes de A han de ser iguals a les files de B.");
			return;
		}

		int repetir;

		do {

			// Creem les matrius
			int[][] matA = new int[filesA][columnesA];
			int[][] matB = new int[filesB][columnesB];
			int[][] matResultat = new int[filesA][columnesB];

			int opcio;

		// Escollir mètode d'introducció de dades
		do {
			System.out.println("1 Introduir valors per teclat");
			System.out.println("2 Llegir valors des d'arxiu");
			System.out.print("Escull opció: ");
			opcio = teclat.nextInt();
		} while (opcio != 1 && opcio != 2);
		
// Per teclat
		if (opcio == 1) {
			System.out.println("\nIntrodueix valors Matriu A:");
			for (int i = 0; i < filesA; i++) {
				for (int j = 0; j < columnesA; j++) {
					System.out.print("A[" + i + "][" + j + "]: ");
					matA[i][j] = teclat.nextInt();
				}
			}
			System.out.println("\nIntrodueix valors Matriu B:");
			for (int i = 0; i < filesB; i++) {
				for (int j = 0; j < columnesB; j++) {
					System.out.print("B[" + i + "][" + j + "]: ");
					matB[i][j] = teclat.nextInt();
				}
			}
		}
// Per fitxer
		else {
			System.out.print("Nom fitxer Matriu A: ");
			String fitxerA = teclat.next();
			if (!fitxerA.endsWith(".txt"))
				fitxerA += ".txt";

			System.out.print("Nom fitxer Matriu B: ");
			String fitxerB = teclat.next();
			if (!fitxerB.endsWith(".txt"))
				fitxerB += ".txt";

			try (Scanner lectorA = new Scanner(new File(fitxerA));
					Scanner lectorB = new Scanner(new File(fitxerB))) {

				for (int i = 0; i < filesA; i++) {
					for (int j = 0; j < columnesA; j++) {
						if (!lectorA.hasNextInt()) {
							System.out.println("Error: Fitxer A incorrecte.");
							return;
						}
						matA[i][j] = lectorA.nextInt();
					}
				}

				for (int i = 0; i < filesB; i++) {
					for (int j = 0; j < columnesB; j++) {
						if (!lectorB.hasNextInt()) {
							System.out.println("Error: Fitxer B incorrecte.");
							return;
						}
						matB[i][j] = lectorB.nextInt();
					}
				}

			} catch (FileNotFoundException e) {
				System.out.println("Error: No s'ha trobat algun fitxer.");
				return;
			}
		}

//Crear fils
		//Calcular quants en necesitem (un per cada posicio de la matriu resultat)
		int totalFils = filesA * columnesB;
		MultipHilo[] tasques = new MultipHilo[totalFils]; //Array per guardar les tasques
		Thread[] fils = new Thread[totalFils]; //Pels fils

		int index = 0;
		//Creem fil x cada posicio de la matriu
		for (int i = 0; i < filesA; i++) {
			for (int j = 0; j < columnesB; j++) {
				//Creem la tasca indicant fila i columna sha de calcular
				tasques[index] = new MultipHilo(matA, matB, i, j);
				fils[index] = new Thread(tasques[index]); //Creem el fil asociat a la tasca
				fils[index].start(); //Iniciem el fil
				index++;
			}
		}

		// Fil principal espera a que acabin tots els fils
		for (int i = 0; i < totalFils; i++) {
			try {
				fils[i].join();
			} catch (InterruptedException e) {
				System.out.println("Fil interromput.");
			}
		}

		// Recollim resultats
		index = 0;
		for (int i = 0; i < filesA; i++) {
			for (int j = 0; j < columnesB; j++) {
				matResultat[i][j] = tasques[index].getValor();
				index++;
			}
		}

		// Mostrar resultat
		System.out.println("\nMatriu Resultat:");
		for (int i = 0; i < filesA; i++) {
			for (int j = 0; j < columnesB; j++) {
				System.out.print(matResultat[i][j] + "\t");
			}
			System.out.println();
		}

		// Guardar en fitxer
		System.out.print("\nVols guardar el resultat? (1=Si / 0=No): ");
		int guardar = teclat.nextInt();

		if (guardar == 1) {

			System.out.print("Nom fitxer sortida: ");
			String sortida = teclat.next();
			if (!sortida.endsWith(".txt"))
				sortida += ".txt";

			try (BufferedWriter escriptor = new BufferedWriter(new FileWriter(sortida))) {

				for (int i = 0; i < filesA; i++) {
					for (int j = 0; j < columnesB; j++) {
						escriptor.write(matResultat[i][j] + " ");
					}
					escriptor.newLine();
				}

				System.out.println("Fitxer guardat correctament.");

			} catch (IOException e) {
				System.out.println("Error en guardar el fitxer.");
			}
		}

		System.out.print("\nVols fer una altra multiplicació? (1 = Si / 0 = No): ");
		repetir = teclat.nextInt();

	} while (repetir == 1);

	System.out.println("Programa finalitzat.");

} catch (NumberFormatException e) {
	System.out.println("Error: Els arguments han de ser números enters.");
		}
	}
}
