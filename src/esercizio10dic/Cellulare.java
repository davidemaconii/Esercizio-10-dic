package esercizio10dic;

public class Cellulare {
	private double creditoDisponibile;
	private int chiamateEffettuate;
	private double tariffa;
	
	public double getCreditoDisponibile() {
		return creditoDisponibile;
	}
	
	public double getTariffa() {
		return tariffa;
	}
	public void ricarica(double importo) {
		
		if(importo == 5 || importo == 10 || importo == 25) {
			creditoDisponibile += importo;
			
			System.out.println("Ricarica effettuata con successo!");
			System.out.println("Credito disponibile: " + creditoDisponibile + " euro");
		
		} else {
			System.out.println("Importo non valido!");
			System.out.println("Credito disponibile: " + creditoDisponibile + " euro");
		}
	}
		public void impostaTariffa(double tariffa) {
			
			if (tariffa > 0) {
				this.tariffa = tariffa;
				
				System.out.println("Tariffa impostata con successo!");
				System.out.println("Nuova tariffa: " + tariffa + " centesimi al minuto");
			} else {
				System.out.println("Tariffa non valida");
			}
			
		}
		public void chiamata(String numeroTelefonico, int minutiDurata) {
			if (creditoDisponibile > 0 && tariffa > 0 && minutiDurata > 0) {
				double costoChiamata = (tariffa * minutiDurata) / 100;
			
				if (creditoDisponibile >= costoChiamata) {
					
					creditoDisponibile -= costoChiamata;
										
					System.out.println("Chiamata al numero: " + numeroTelefonico);
			        System.out.println("Durata: " + minutiDurata + " minuti");
			        System.out.println("Costo chiamata: " + costoChiamata + " euro");
			        System.out.println("Credito residuo: " + creditoDisponibile + " euro");
			        
				} else {
					
					creditoDisponibile = 0; 
										
					System.out.println("Chiamata interrotta! Credito insufficiente.");
		            System.out.println("Credito residuo: " + creditoDisponibile + " euro");			
		        }
				
				chiamateEffettuate++;
				
			} else {

			        System.out.println("Impossibile effettuare la chiamata!");
			        System.out.println("Credito assente o tariffa non impostata.");
			    }
			}
		
		public void mostraCredito() {
			
			
			System.out.println("Credito disponibile: " + creditoDisponibile + " euro");
		}
		
		public void mostraChiamate() {

		    System.out.println("Chiamate effettuate: " + chiamateEffettuate);
		}
		
		public void azzeraChiamate() {

		    chiamateEffettuate = 0;

		    System.out.println("Contatore chiamate azzerato con successo!");

		}
}
