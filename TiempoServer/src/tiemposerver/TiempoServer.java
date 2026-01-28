/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiemposerver;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 *
 * @author raul
 */
public class TiempoServer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       try(ServerSocket serverSocket= new ServerSocket(50000)){
           try(Socket socket = serverSocket.accept()){
               
               DataInputStream din = new DataInputStream(socket.getInputStream());
               DataOutputStream dout = new DataOutputStream(socket.getOutputStream());
               
               String comando ="";
               
               while(!comando.equalsIgnoreCase("END")){
                   comando= din.readUTF();
                   switch (comando.toUpperCase()) {
                       case "DAY"->{
                            dout.writeUTF(String.valueOf(LocalDate.now().getDayOfMonth()));
                           dout.flush();
                       }
                       case "MONTH"->{
                            dout.writeUTF(String.valueOf(LocalDate.now().getMonth()));
                           dout.flush();
                       }
                       case "YEAR"->{
                           dout.writeUTF(String.valueOf(LocalDate.now().getYear()));
                           dout.flush();
                       }
                       case "TIME"->{
                          dout.writeUTF(String.valueOf(LocalTime.now()));
                           dout.flush();
                       }
                       case "ALL"->{
                           dout.writeUTF(String.valueOf(LocalDateTime.now()));
                           dout.flush();
                       }case "END"->{
                           dout.writeUTF("Adios");
                           dout.flush();
                       }default->{
                           dout.writeUTF("El comando "+comando+" no se ha reconocido");
                           dout.flush();
                       }
                       
                   }
                   System.out.println("Comando recibido: "+comando);
               }
           }
       } catch (IOException ex) {
            System.getLogger(TiempoServer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
}
