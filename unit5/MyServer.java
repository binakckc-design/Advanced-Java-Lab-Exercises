package unit5;

import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.UnicastRemoteObject;

public class MyServer extends UnicastRemoteObject implements Adder {
    protected MyServer() throws RemoteException {
        super();
    }
    public static void main(String[] args) throws RemoteException {
        Registry reg = LocateRegistry.createRegistry(5000);
        reg.rebind("uniquename", new MyServer());
        System.out.println("Server is Now Ready..");
    }
    public int add(int x, int y) throws RemoteException {
        return x + y;
    }
}