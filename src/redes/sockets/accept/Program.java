package redes.sockets.accept;

import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) throws IOException {

        ServerSocket server = new ServerSocket(3322);
        System.out.println("Servidor iniciado na porta 3322");


        Socket client = new Socket("127.0.0.1", 3322);

        PrintStream saida = new PrintStream(client.getOutputStream());
        saida.println("OI");



        Scanner sc = new Scanner(client.getInputStream());

        //OUTRAS LÓGICAS AQUI
    }
}
