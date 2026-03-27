package sd;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class Servidor {

    private static final int PORTA = 5000;
    private static final int MAX_CLIENTES = 5;

    private static Set<String> clientesAtivos = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORTA);
        ExecutorService pool = Executors.newFixedThreadPool(MAX_CLIENTES);

        System.out.println("Servidor iniciado na porta " + PORTA);
        System.out.println("Máximo de clientes simultâneos: " + MAX_CLIENTES);

        while (true) {
            Socket socket = serverSocket.accept();
            String ip = socket.getInetAddress().getHostAddress();

            if (clientesAtivos.size() >= MAX_CLIENTES) {
                System.out.println("Conexão recusada - limite atingido: " + ip);
                socket.close();
                continue;
            }
            
            if (clientesAtivos.contains(ip)) {
                System.out.println("Conexão recusada - IP já conectado: " + ip);
                socket.close();
                continue;
            }

            clientesAtivos.add(ip);
            System.out.println("Cliente conectado: " + ip + " (Ativos: " + clientesAtivos.size() + "/" + MAX_CLIENTES + ")");
            pool.execute(new ClienteHandler(socket, ip, clientesAtivos));
        }
    }
}