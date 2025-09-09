package edu.escuelaing.arep.common;

import com.google.gson.Gson;

/**
 * Clase para manejar respuestas HTTP en formato JSON
 */
public class HttpResponse {
    private static final Gson gson = new Gson();
    
    /**
     * Crea una respuesta HTTP 200 OK con JSON
     */
    public static String ok(String jsonBody) {
        return buildResponse(200, "OK", jsonBody);
    }
    
    /**
     * Crea una respuesta HTTP 400 Bad Request con JSON
     */
    public static String badRequest(String jsonBody) {
        return buildResponse(400, "Bad Request", jsonBody);
    }
    
    /**
     * Crea una respuesta HTTP 404 Not Found con JSON
     */
    public static String notFound(String jsonBody) {
        return buildResponse(404, "Not Found", jsonBody);
    }
    
    /**
     * Crea una respuesta HTTP con HTML (para el cliente web)
     */
    public static String html(String htmlContent) {
        return "HTTP/1.1 200 OK\r\n"
             + "Content-Type: text/html; charset=UTF-8\r\n"
             + "Content-Length: " + htmlContent.getBytes().length + "\r\n"
             + "\r\n"
             + htmlContent;
    }
    
    private static String buildResponse(int statusCode, String statusText, String jsonBody) {
        return "HTTP/1.1 " + statusCode + " " + statusText + "\r\n"
             + "Content-Type: application/json; charset=UTF-8\r\n"
             + "Content-Length: " + jsonBody.getBytes().length + "\r\n"
             + "\r\n"
             + jsonBody;
    }
    
    /**
     * Convierte un objeto a JSON
     */
    public static String toJson(Object obj) {
        return gson.toJson(obj);
    }
}
