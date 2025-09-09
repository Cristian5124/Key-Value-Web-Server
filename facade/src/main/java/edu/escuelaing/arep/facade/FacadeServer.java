package edu.escuelaing.arep.facade;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;

import edu.escuelaing.arep.common.HttpResponse;
import edu.escuelaing.arep.common.HttpUtils;

/**
 * Servidor HTTP Fachada que valida y reenvía peticiones al backend
 */
public class FacadeServer {
    private static final int PORT = 36000;
    private final FacadeService facadeService = new FacadeService();
    
    public static void main(String[] args) {
        new FacadeServer().start();
    }
    
    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Facade Server iniciado en puerto " + PORT);
            System.out.println("Cliente web disponible en: http://localhost:" + PORT);
            
            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {
                    handleRequest(clientSocket);
                } catch (IOException e) {
                    System.err.println("Error manejando request: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Error iniciando servidor: " + e.getMessage());
        }
    }
    
    private void handleRequest(Socket clientSocket) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
        
        try {
            String url = HttpUtils.extractUrl(in);
            
            String line;
            while ((line = in.readLine()) != null && !line.isEmpty()) {
            }
            
            String response = processRequest(url);
            out.println(response);
            
        } catch (Exception e) {
            String errorResponse = "HTTP/1.1 500 Internal Server Error\r\n"
                                 + "Content-Type: application/json; charset=UTF-8\r\n"
                                 + "\r\n"
                                 + "{\"error\":\"internal_server_error\"}";
            out.println(errorResponse);
        }
    }
    
    private String processRequest(String url) {
        String path = HttpUtils.extractPath(url);
        Map<String, String> params = HttpUtils.extractQueryParams(url);
        
        switch (path) {
            case "/":
            case "/index.html":
                return HttpResponse.html(WebClientGenerator.generateWebClient());
            case "/setkv":
                return facadeService.handleSetKv(params);
            case "/getkv":
                return facadeService.handleGetKv(params);
            default:
                return "HTTP/1.1 404 Not Found\r\n"
                     + "Content-Type: application/json; charset=UTF-8\r\n"
                     + "\r\n"
                     + "{\"error\":\"endpoint_not_found\"}";
        }
    }
}
