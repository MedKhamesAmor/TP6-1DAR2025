package rmiServer;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.ConversionImpl;
import rmiService.IConversion;

public class ConversionServer {
    public static void main(String[] args) {
        try {
            // i
            LocateRegistry.createRegistry(1099);
            System.out.println("Registre RMI démarré sur le port 1099.");

            // ii
            IConversion conversionService = new ConversionImpl();

            // iii
            Registry registry = LocateRegistry.getRegistry();
            registry.rebind("conversionService", conversionService);

            System.out.println("Service de conversion publié sous le nom 'conversionService'.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}