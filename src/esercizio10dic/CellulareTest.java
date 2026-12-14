package esercizio10dic;
import java.util.Scanner;
public class CellulareTest {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Cellulare mioCellulare = new Cellulare();
        int scelta;

        do {

            System.out.println("\n===== MENU CELLULARE =====");
            System.out.println("1. Ricarica credito");
            System.out.println("2. Imposta tariffa");
            System.out.println("3. Effettua chiamata");
            System.out.println("4. Visualizza credito");
            System.out.println("5. Visualizza chiamate effettuate");
            System.out.println("6. Azzera chiamate");
            System.out.println("7. Spegni cellulare");
            System.out.print("Scegli un'opzione: ");

            scelta = input.nextInt();

            switch (scelta) {

                case 1:
                    System.out.print("Inserisci importo ricarica (5, 10 o 25 euro): ");
                    double importo = input.nextDouble();
                    mioCellulare.ricarica(importo);
                    break;

                case 2:
                    System.out.print("Inserisci tariffa in centesimi al minuto: ");
                    double tariffa = input.nextDouble();
                    mioCellulare.impostaTariffa(tariffa);
                    break;

                case 3:
                	if (mioCellulare.getCreditoDisponibile() >0 && mioCellulare.getTariffa() > 0) {
                		
	                    System.out.print("Inserisci numero telefonico: ");
	                    String numeroTelefonico = input.next();
	                    
	                    System.out.print("Inserisci durata della chiamata in minuti: ");
	                    int minutiDurata = input.nextInt();
	                    
	                    mioCellulare.chiamata(numeroTelefonico, minutiDurata);
	                    
                	} else {
                		
                		System.out.println("Impossibile effettuare la chiamata!");
                		System.out.println("Credito assente o tariffa non impostata.");

                	}
                    break;

                case 4:
                    mioCellulare.mostraCredito();
                    break;

                case 5:
                    mioCellulare.mostraChiamate();
                    break;

                case 6:
                    mioCellulare.azzeraChiamate();
                    break;

                case 7:
                    System.out.println("Cellulare spento. Arrivederci!");
                    break;

                default:
                    System.out.println("Scelta non valida! Riprova.");
                    break;

            }

        } while (scelta != 7);

        input.close();
        System.exit(0);
    }

}
