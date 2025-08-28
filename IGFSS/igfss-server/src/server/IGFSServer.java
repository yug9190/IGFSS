package server;

import storage.FileManager;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class IGFSServer {
    public static final int PORT = 5555;

    public static void main(String[] args) {
        FileManager fileManager = new FileManager();
        System.out.println("IGFSS Server starting on port " + PORT + " ...");
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket client = serverSocket.accept();
                System.out.println("Client connected: " + client.getRemoteSocketAddress());
                Thread t = new Thread(new ClientHandler(client, fileManager));
                t.start(); // thread-per-connection
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
