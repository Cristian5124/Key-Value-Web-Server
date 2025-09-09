package edu.escuelaing.arep.facade;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Cliente HTTP para comunicarse con el backend
 */
public class BackendClient {
    private static final String BACKEND_HOST = "localhost";
    private static final int BACKEND_PORT = 36001;
    
    /**
     * Envía una petición GET al backend
     */
    public String sendGetRequest(String endpoint) throws IOException {
        String url = "http://" + BACKEND_HOST + ":" + BACKEND_PORT + endpoint;
        URL obj = new URL(url);
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("User-Agent", "Facade-Client/1.0");
        
        int responseCode = con.getResponseCode();
        
        BufferedReader in;
        if (responseCode >= 200 && responseCode < 300) {
            in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        } else {
            in = new BufferedReader(new InputStreamReader(con.getErrorStream()));
        }
        
        String inputLine;
        StringBuilder response = new StringBuilder();
        
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();
        
        return "HTTP/1.1 " + responseCode + " " + con.getResponseMessage() + "\r\n"
             + "Content-Type: application/json; charset=UTF-8\r\n"
             + "Content-Length: " + response.length() + "\r\n"
             + "\r\n"
             + response.toString();
    }
}
