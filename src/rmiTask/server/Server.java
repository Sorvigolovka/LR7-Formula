package rmiTask.server;

import rmiTask.interfaces.Formula;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            Formula stub = new FormulaImpl();
            // Створюємо та запускаємо RMI-реєстр на порту 1099
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("FormulaService", stub);
            System.out.println("Server is ready and listening on port 1099...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
