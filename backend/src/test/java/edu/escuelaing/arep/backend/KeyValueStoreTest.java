package edu.escuelaing.arep.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test para la funcionalidad básica de KeyValueStore
 */
public class KeyValueStoreTest {
    
    private KeyValueStore store;
    
    @BeforeEach
    public void setUp() {
        store = new KeyValueStore();
    }
    
    @Test
    public void testPutAndGetValue() {
        String key = "testKey";
        String value = "testValue";
        
        boolean isNew = store.put(key, value);
        String retrievedValue = store.get(key);
        
        assertTrue(isNew, "Should return true for new key");
        assertEquals(value, retrievedValue, "Retrieved value should match stored value");
    }
    
    @Test
    public void testUpdateExistingKey() {
        String key = "existingKey";
        String originalValue = "originalValue";
        String updatedValue = "updatedValue";
        
        boolean isNewFirst = store.put(key, originalValue);
        boolean isNewSecond = store.put(key, updatedValue);
        String retrievedValue = store.get(key);
        
        assertTrue(isNewFirst, "First put should return true");
        assertFalse(isNewSecond, "Second put should return false for existing key");
        assertEquals(updatedValue, retrievedValue, "Should return updated value");
    }
    
    @Test
    public void testGetNonExistentKey() {
        String nonExistentKey = "nonExistent";
        
        String result = store.get(nonExistentKey);
        
        assertNull(result, "Should return null for non-existent key");
    }
}