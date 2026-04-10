package tp3;

public class Vehicule {
 protected String matricule,marque ;
  public Vehicule(String matricule,String marque) {
	  this.matricule=matricule;
	  this.marque=marque;
 
  }
  public void stationner() {
	  System.out.println("la vehicule se gare dans le parking");
  }
  public void afficher() {
	  System.out.println("Matricule: "+this.matricule+ " marque: "+this.marque);
  }
  
 
}
