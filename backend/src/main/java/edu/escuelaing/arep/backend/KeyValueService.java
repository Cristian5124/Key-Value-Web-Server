package edu.escuelaing.arep.backend;

import java.util.Map;

import edu.escuelaing.arep.common.HttpResponse;
import edu.escuelaing.arep.common.HttpUtils;
import edu.escuelaing.arep.common.KeyValueResponse;

/**
 * Servicio que maneja las operaciones de llave-valor
 */
public class KeyValueService {
    private final KeyValueStore store = new KeyValueStore();
    
    /**
     * Maneja la operación setkv
     */
    public String handleSetKv(Map<String, String> params) {
        String key = HttpUtils.trim(params.get("key"));
        String value = HttpUtils.trim(params.get("value"));
        
        if (!HttpUtils.isValidKey(key) || !HttpUtils.isValidValue(value)) {
            KeyValueResponse errorResponse = KeyValueResponse.error("bad_request", key);
            errorResponse.setMessage("Key and value are required and key cannot be empty");
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
        
        boolean isNew = store.put(key, value);
        KeyValueResponse response = KeyValueResponse.created(key, value);
        
        return HttpResponse.ok(HttpResponse.toJson(response));
    }
    
    /**
     * Maneja la operación getkv
     */
    public String handleGetKv(Map<String, String> params) {
        String key = HttpUtils.trim(params.get("key"));
        
        if (!HttpUtils.isValidKey(key)) {
            KeyValueResponse errorResponse = KeyValueResponse.error("bad_request", key);
            errorResponse.setMessage("Key is required and cannot be empty");
            return HttpResponse.badRequest(HttpResponse.toJson(errorResponse));
        }
        
        String value = store.get(key);
        if (value == null) {
            KeyValueResponse errorResponse = KeyValueResponse.error("key_not_found", key);
            return HttpResponse.notFound(HttpResponse.toJson(errorResponse));
        }
        
        KeyValueResponse response = KeyValueResponse.found(key, value);
        return HttpResponse.ok(HttpResponse.toJson(response));
    }
}
