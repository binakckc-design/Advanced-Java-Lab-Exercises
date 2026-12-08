package unit5;
import java.io.*;
import java.rmi.registry.*;

public class MyClient {
    public static void main(String[] args) throws IOException {
        try{
            Registry reg=LocateRegistry.getRegistry("localhost",5000);
            Adder ad=(Adder)reg.lookup("uniquename");
            System.out.println("Addition:"+ad.add(20,30));
        }
        catch(Exception ex)
        {
            System.out.println(ex.getMessage());
        }
        
    }
}