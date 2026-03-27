package sd;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    
    public static void main(String[] args) {
        String host = "127.0.0.1";
        int porta = 5000;
        
        try (Socket socket = new Socket(host, porta);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner scanner = new Scanner(System.in)) {
            
            System.out.println("Conectado ao servidor em " + host + ":" + porta);
            System.out.println("Comandos disponíveis: TIME, DATE, UPPER <texto>, REVERSE <texto>, SAIR");
            System.out.println("------------------------------------------------");
            
            while (true) {
                System.out.print("Digite comando: ");
                String comando = scanner.nextLine();
                
                if (comando.equalsIgnoreCase("sair") || comando.equalsIgnoreCase("exit")) {
                    System.out.println("Encerrando cliente...");
                    break;
                }
                
                out.println(comando);
                
                String resposta = in.readLine();
                System.out.println("Resposta: " + resposta);
                System.out.println();
            }
            
        } catch (IOException e) {
            System.err.println("Erro de conexão: " + e.getMessage());
        }
    }
}