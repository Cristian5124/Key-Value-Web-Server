package edu.escuelaing.arep.facade;

import java.io.IOException;
import java.util.Map;

import edu.escuelaing.arep.common.HttpResponse;
import edu.escuelaing.arep.common.HttpUtils;
import edu.escuelaing.arep.common.KeyValueResponse;

/**
 * Servicio que valida peticiones y las reenvía al backend
 */
public class FacadeService {
    private static final int MAX_KEY_LENGTH = 100;
    private static final int MAX_VALUE_LENGTH = 1000;
    
    private final BackendClient backendClient = new BackendClient();
    
    /**
     * Maneja la operación setkv con validaciones
     */
    public String handleSetKv(Map<String, String> params) {
        String key = HttpUtils.trim(params.get("key"));
        String value = HttpUtils.trim(params.get("value"));
        
        String validationError = validateSetKvParams(key, value);
        if (validationError != null) {
            return validationError;
        }
        
        try {
            String endpoint = "/setkv?key=" + encodeParam(key) + "&value=" + encodeParam(value);
            return backendClient.sendGetRequest(endpoint);
        } catch (IOException e) {
            KeyValueResponse errorResponse = KeyValueResponse.error("backend_unavailable", key);
            errorResponse.setMessage("Backend service is unavailable");
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
    }
    
    /**
     * Maneja la operación getkv con validaciones
     */
    public String handleGetKv(Map<String, String> params) {
        String key = HttpUtils.trim(params.get("key"));
        
        String validationError = validateGetKvParams(key);
        if (validationError != null) {
            return validationError;
        }
        
        try {
            String endpoint = "/getkv?key=" + encodeParam(key);
            return backendClient.sendGetRequest(endpoint);
        } catch (IOException e) {
            KeyValueResponse errorResponse = KeyValueResponse.error("backend_unavailable", key);
            errorResponse.setMessage("Backend service is unavailable");
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
    }
    
    private String validateSetKvParams(String key, String value) {
        if (!HttpUtils.isValidKey(key)) {
            KeyValueResponse errorResponse = KeyValueResponse.error("invalid_key", key);
            errorResponse.setMessage("Key is required and cannot be empty");
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
        
        if (!HttpUtils.isValidValue(value)) {
            KeyValueResponse errorResponse = KeyValueResponse.error("invalid_value", key);
            errorResponse.setMessage("Value is required");
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
        
        if (key.length() > MAX_KEY_LENGTH) {
            KeyValueResponse errorResponse = KeyValueResponse.error("key_too_long", key);
            errorResponse.setMessage("Key exceeds maximum length of " + MAX_KEY_LENGTH);
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
        
        if (value.length() > MAX_VALUE_LENGTH) {
            KeyValueResponse errorResponse = KeyValueResponse.error("value_too_long", key);
            errorResponse.setMessage("Value exceeds maximum length of " + MAX_VALUE_LENGTH);
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
        
        return null;
    }
    
    private String validateGetKvParams(String key) {
        if (!HttpUtils.isValidKey(key)) {
            KeyValueResponse errorResponse = KeyValueResponse.error("invalid_key", key);
            errorResponse.setMessage("Key is required and cannot be empty");
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
        
        if (key.length() > MAX_KEY_LENGTH) {
            KeyValueResponse errorResponse = KeyValueResponse.error("key_too_long", key);
            errorResponse.setMessage("Key exceeds maximum length of " + MAX_KEY_LENGTH);
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
        
        return null;
    }
    
    private String encodeParam(String param) {
        try {
            return java.net.URLEncoder.encode(param, "UTF-8");
        } catch (Exception e) {
            return param;
        }
    }
}
