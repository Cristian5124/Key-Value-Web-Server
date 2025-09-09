package edu.escuelaing.arep.common;

import java.io.BufferedReader;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Utilidades para parsing de HTTP
 */
public class HttpUtils {
    
    /**
     * Extrae la URL de la primera línea de la request HTTP
     */
    public static String extractUrl(BufferedReader in) throws IOException {
        String firstLine = in.readLine();
        if (firstLine == null) return "";
        
        String[] parts = firstLine.split(" ");
        return parts.length > 1 ? parts[1] : "";
    }
    
    /**
     * Extrae los parámetros de query de una URL
     */
    public static Map<String, String> extractQueryParams(String url) {
        Map<String, String> params = new HashMap<>();
        
        int questionMarkIndex = url.indexOf('?');
        if (questionMarkIndex == -1) return params;
        
        String queryString = url.substring(questionMarkIndex + 1);
        String[] pairs = queryString.split("&");
        
        for (String pair : pairs) {
            String[] keyValue = pair.split("=", 2);
            if (keyValue.length == 2) {
                try {
                    String key = URLDecoder.decode(keyValue[0], StandardCharsets.UTF_8.toString());
                    String value = URLDecoder.decode(keyValue[1], StandardCharsets.UTF_8.toString());
                    params.put(key, value);
                } catch (Exception e) {
                }
            }
        }
        
        return params;
    }
    
    /**
     * Extrae el path de una URL (sin parámetros)
     */
    public static String extractPath(String url) {
        int questionMarkIndex = url.indexOf('?');
        return questionMarkIndex == -1 ? url : url.substring(0, questionMarkIndex);
    }
    
    /**
     * Valida que una llave sea válida (no null, no vacía después de trim)
     */
    public static boolean isValidKey(String key) {
        return key != null && !key.trim().isEmpty();
    }
    
    /**
     * Valida que un valor sea válido (no null)
     */
    public static boolean isValidValue(String value) {
        return value != null;
    }
    
    /**
     * Limpia espacios en blanco de una cadena
     */
    public static String trim(String str) {
        return str == null ? null : str.trim();
    }
}
