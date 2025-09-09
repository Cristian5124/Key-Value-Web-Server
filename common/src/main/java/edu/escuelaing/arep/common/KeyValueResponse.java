package edu.escuelaing.arep.common;

/**
 * Modelo para representar respuestas del servicio de llave-valor
 */
public class KeyValueResponse {
    private String key;
    private String value;
    private String status;
    private String error;
    private String message;
    
    public KeyValueResponse() {}
    
    public KeyValueResponse(String key, String value) {
        this.key = key;
        this.value = value;
    }
    
    public KeyValueResponse(String key, String value, String status) {
        this.key = key;
        this.value = value;
        this.status = status;
    }
    
    /**
     * Crea una respuesta de error
     */
    public static KeyValueResponse error(String error, String key) {
        KeyValueResponse response = new KeyValueResponse();
        response.error = error;
        response.key = key;
        return response;
    }
    
    /**
     * Crea una respuesta exitosa para set
     */
    public static KeyValueResponse created(String key, String value) {
        return new KeyValueResponse(key, value, "created");
    }
    
    /**
     * Crea una respuesta exitosa para get
     */
    public static KeyValueResponse found(String key, String value) {
        return new KeyValueResponse(key, value);
    }
    
    // Getters y setters
    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
