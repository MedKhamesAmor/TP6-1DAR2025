package rmiClient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.IConversion;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            // ii.
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            IConversion service = (IConversion) registry.lookup("conversionService");

            // iii.
            double montant = 500;
            double resultat = service.convertirMontant(montant);
            System.out.println("Résultat de la conversion de " + montant + " = " + resultat);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}