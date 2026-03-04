package tp2collection;

public class Test {

    public static void main(String[] args) {

        DossierPharmacie dp = new DossierPharmacie("Pharma Centrale");

        String[] ord1 = {"Doliprane", "Vitamine C"};
        String[] ord2 = {"Ibuprofene", "Doliprane"};

        dp.nouveauPatient("Ali", ord1);
        dp.nouveauPatient("Salah", ord2);

        dp.ajoutMedicament("Ali", "Aspirine");

        dp.affiche();

        System.out.println(dp.affichePatientAvecMedicament("Doliprane"));
    }
}
