/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiempocliente;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

/**
 *
 * @author raul
 */
public class TiempoCliente {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try(Socket socket = new Socket("127.0.0.1",50000)){
            
            DataOutputStream dout = new DataOutputStream(socket.getOutputStream());
            DataInputStream din = new DataInputStream(socket.getInputStream());
            
            String comando = "";
            while(!comando.equalsIgnoreCase("END")){
                comando = sc.nextLine();
                dout.writeUTF(comando);
                dout.flush();
                System.out.println(din.readUTF());
            }
            
        } catch (IOException ex) {
            System.getLogger(TiempoCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
}
