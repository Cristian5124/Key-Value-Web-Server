package edu.escuelaing.arep.backend;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Almacén de datos en memoria para los pares llave-valor
 */
public class KeyValueStore {
    private final Map<String, String> store = new ConcurrentHashMap<>();
    
    /**
     * Almacena o actualiza un par llave-valor
     * @param key La llave
     * @param value El valor
     * @return true si es una nueva llave, false si se actualizó
     */
    public boolean put(String key, String value) {
        String previousValue = store.put(key, value);
        return previousValue == null;
    }
    
    /**
     * Obtiene un valor por su llave
     * @param key La llave a buscar
     * @return El valor asociado o null si no existe
     */
    public String get(String key) {
        return store.get(key);
    }
    
    /**
     * Verifica si existe una llave
     * @param key La llave a verificar
     * @return true si existe, false si no
     */
    public boolean contains(String key) {
        return store.containsKey(key);
    }
}
