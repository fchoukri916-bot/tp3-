package tp3;

public class TestParking {
    public static void main(String[] args) {
        Vehicule[] v = new Vehicule[4];

        v[0] = new Voiture("86234q", "dacia", 5);
        v[1] = new Voiture("386qs", "nissan", 3);
        v[2] = new Moto("23dgf", "mercidice", true);
        v[3] = new Camion("213ef", "tabrouit", 18.5);

        System.out.println(" Tous les véhicules");
        for (int i = 0; i < v.length; i++) {
            System.out.println("--- Véhicule " + (i+1) + " ---");
            v[i].afficher();
            v[i].stationner();
            System.out.println();
        }
        System.out.println("les voitures");
        for (int i = 0; i < v.length; i++) {
            if (v[i] instanceof Voiture) {
                v[i].afficher();
                v[i].stationner();
                System.out.println();
            }
        }
        System.out.println("Test downcasting ");
        Vehicule x = new Moto("213sf", "mercidice", true);

        if (x instanceof Voiture) {
            Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Downcasting impossible : x n'est pas une Voiture, c'est une " + x.getClass().getSimpleName());
        }
        if (x instanceof Moto) {
            Moto m1 = (Moto) x;
            System.out.println("Downcasting vers Moto réussi !");
            m1.afficher();
        }
    }
}
