package rmiTask.client;

import rmiTask.interfaces.Formula;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            Formula stub = (Formula) registry.lookup("FormulaService");
            
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter x: ");
            double x = scanner.nextDouble();
            System.out.print("Enter z: ");
            double z = scanner.nextDouble();
            
            double result = stub.calculate(x, z);
            System.out.println("Result from server: " + result);
            
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
