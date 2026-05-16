package rmiTask.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Formula extends Remote {
    double calculate(double x, double z) throws RemoteException;
}
