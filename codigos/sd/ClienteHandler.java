package sd;

import java.io.*;
import java.net.*;
import java.time.*;
import java.util.*;

public class ClienteHandler implements Runnable {

    private Socket socket;
    private String ip;
    private Set<String> clientesAtivos;

    public ClienteHandler(Socket socket, String ip, Set<String> clientesAtivos) {
        this.socket = socket;
        this.ip = ip;
        this.clientesAtivos = clientesAtivos;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {
            String mensagem;
            
            while ((mensagem = in.readLine()) != null) {
                System.out.println("[" + ip + "] Comando: " + mensagem);
                String resposta = processar(mensagem);
                out.println(resposta);
                System.out.println("[" + ip + "] Resposta: " + resposta);
            }

        } catch (IOException e) {
            System.out.println("Erro com cliente " + ip + ": " + e.getMessage());
        } finally {
            clientesAtivos.remove(ip);
            System.out.println("Cliente desconectado: " + ip + " (Ativos restantes: " + clientesAtivos.size() + ")");
            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Erro ao fechar socket do cliente " + ip);
            }
        }
    }

    private String processar(String msg) {
        if (msg == null || msg.trim().isEmpty()) {
            return "Comando inválido - mensagem vazia";
        }
        
        if (msg.equalsIgnoreCase("TIME")) {
            return LocalTime.now().toString();
        }
        
        if (msg.equalsIgnoreCase("DATE")) {
            return LocalDate.now().toString();
        }
        
        if (msg.startsWith("UPPER ")) {
            return msg.substring(6).toUpperCase();
        }
        
        if (msg.startsWith("REVERSE ")) {
            return new StringBuilder(msg.substring(8)).reverse().toString();
        }
        
        return "Comando inválido. Comandos disponíveis: TIME, DATE, UPPER <texto>, REVERSE <texto>";
    }
}