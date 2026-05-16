package rmiTask.server;

import rmiTask.interfaces.Formula;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class FormulaImpl extends UnicastRemoteObject implements Formula {
    public FormulaImpl() throws RemoteException {
        super();
    }

    @Override
    public double calculate(double x, double z) throws RemoteException {
        // y = sqrt(x^2 + z^2) + sin(x * z)
        return Math.sqrt(x * x + z * z) + Math.sin(x * z);
    }
}
