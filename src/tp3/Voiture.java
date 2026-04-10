package tp3;

public class Voiture extends Vehicule{
private int nbPorts;
 public Voiture(int nbPorts,String matricule ,String marque) {
	 super( matricule,marque);
	 this.nbPorts=nbPorts;
 }
 public void stationner() {
	 System.out.println("La voiture se garre dans une place standard");
 }
 public void afficher() {
	 super.afficher();
	 System.out.println(" le nombre de prots est "+this.nbPorts);
 }
 
}
