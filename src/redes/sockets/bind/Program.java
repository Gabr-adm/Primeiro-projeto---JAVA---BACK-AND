package redes.sockets.bind;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;

public class Program {

    public static void main(String[] args) throws IOException {

        ServerSocket server = new ServerSocket(3322);
        server.bind(new InetSocketAddress("192.168.0.1", 0));
    }
}
