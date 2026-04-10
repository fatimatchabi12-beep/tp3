package tp3;

public class Camion extends Vehicule{
	private double chargeMax;
	public Camion(String matricule, String marque,double chargeMax) {
		super(matricule, marque);
		 this.chargeMax=chargeMax;
	}
	public void stationner() {
		System.out.println("Le camion se gare dans une zone pour vehicules lourdes");
	}
	public void afficher() {
		super.afficher();
		System.out.println("avec une charge de "+ chargeMax);
	}
	

	
	

}
