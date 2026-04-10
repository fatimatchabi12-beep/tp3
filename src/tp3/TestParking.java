package tp3;

public class TestParking {
	public static void main (String[]args) { 
	Vehicule[] v=new Vehicule[4];	
	v[0]=new Voiture(5,"a1111","audi");
	v[1]=new Voiture(2,"b222","chivrolet");
	v[2]=new Moto("yamaha","v555",true);
	v[3]=new Camion("mhhh345","dacia",14444.50);
	for(int i=0;i< v.length;i++) {
		v[i].stationner();
		v[i].afficher();
		
	}
	for(int i=0;i<v.length;i++) {
		if(v[i]instanceof Voiture) {
			v[i].afficher();
			v[i].stationner();
		}
	}
	
	
	
	
}
}
