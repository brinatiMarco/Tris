package com.example;

import java.net.Socket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;

public class Main {
    public static void main(String[] args) throws IOException{
  
        ServerSocket ss = new ServerSocket(3000);

        Socket s1 = ss.accept();
        BufferedReader in1 = new BufferedReader(new InputStreamReader(s1.getInputStream()));
        PrintWriter out1 = new PrintWriter(s1.getOutputStream(), true);

        out1.println("wait");

        Socket s2 = ss.accept();
        BufferedReader in2 = new BufferedReader(new InputStreamReader(s2.getInputStream()));
        PrintWriter out2 = new PrintWriter(s2.getOutputStream(), true);

        out2.println("ready");
        out1.println("ready");

        String str;
        String arr[];
        String[][] matrice;

        do{
            str = in1.readLine();
            arr = str.split(",");

        }while(true);


        


    }

}