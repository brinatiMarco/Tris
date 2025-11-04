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

        out1.println("WAIT");

        Socket s2 = ss.accept();
        BufferedReader in2 = new BufferedReader(new InputStreamReader(s2.getInputStream()));
        PrintWriter out2 = new PrintWriter(s2.getOutputStream(), true);

        out2.println("READY");
        out1.println("READY");

        String result = "";
        String mossaS = "x";
        int mossa = 0;
        int arr[] = {0, 0, 0, 0, 0, 0, 0, 0, 0};
        String statoPartita = "OK";
        int turno = 1;
        

        
        do{
            if(statoPartita.equals("W") || statoPartita.equals("P")){
                disconnesione(out1, out2);
                s1.close();
                s2.close();
            }

            if(statoPartita.equals("KO")){
                statoPartita = "OK";
            }

            try{
            mossaS = (turno == 1) ? in1.readLine() : in2.readLine();
            }
            catch(IOException e){
                if(turno==1){
                    disconnesione(out1, out2);
                    s2.close();
                }else{
                    disconnesione(out1, out2);
                    s1.close();
                }
            }

            //errore messaggio sbagliato
            try{
                mossa = Integer.parseInt(mossaS);
            }
            catch (NumberFormatException ex){
                statoPartita = "KO";
            }

            if(mossa > 8 || mossa < 0){
                statoPartita = "KO";
            }
            
            //errore casella occupata
            if(statoPartita.equals("OK") && arr[mossa] == 0){
                arr[mossa] = turno;
            }else{
                statoPartita = "KO";
            }

            //controllo se la partita è finita
            if(statoPartita.equals("OK")){
                if(isWin(arr, turno)){
                    statoPartita = "W";
                }else if(isP(arr)){

                    statoPartita = "P";
                }
            }

            //invio risposta al giocatore
            if(turno == 2){
                out2.println(statoPartita);
            }else{
                out1.println(statoPartita);
            }

            //invio griglia all'avversario
            if(!statoPartita.equals("KO")){
                for(int i = 0; i < 9; i++){
                    result += arr[i];
                    result += ",";
                }
                if(statoPartita.equals("W")){
                    result += "L";
                }else{
                    result += statoPartita;
                }

                if(turno == 2){
                    out1.println(result);
                    
                    turno = 1;
                }else{
                    out2.println(result);
                    turno = 2;
                }
                result = "";
                
            }
            

        }while(true);


        


    }


    public static boolean isWin(int arr[], int turno){
        if(arr[0] == turno && arr[1] == turno && arr[2] == turno){
            return true;
        } else if(arr[3] == turno && arr[4] == turno && arr[5] == turno){
            return true;
        }
        else if(arr[6] == turno && arr[7] == turno && arr[8] == turno){
            return true;
        }
        else if(arr[0] == turno && arr[3] == turno && arr[6] == turno){
            return true;
        }
        else if(arr[1] == turno && arr[4] == turno && arr[7] == turno){
            return true;
        }
        else if(arr[2] == turno && arr[5] == turno && arr[8] == turno){
            return true;
        }
        else if(arr[0] == turno && arr[4] == turno && arr[8] == turno){
            return true;
        } else if(arr[2] == turno && arr[4] == turno && arr[6] == turno){
            return true;
        }
        return false;
    }

    public static boolean isP(int arr[]){
        for(int i = 0; i<9; i++){
            if(arr[i] == 0){
                return false;
            }
        }
        return true;
    }

    public static void disconnesione(PrintWriter out1, PrintWriter out2){
        out1.println("DISCONNESSO");
        out2.println("DISCONNESSO");
    }
}