package edu.escuelaing.arep.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

/**
 * Test para el modelo KeyValueResponse
 */
public class KeyValueResponseTest {
    
    @Test
    public void testCreateSuccessResponse() {
        String key = "testKey";
        String value = "testValue";
        
        KeyValueResponse response = KeyValueResponse.created(key, value);
        
        assertEquals(key, response.getKey());
        assertEquals(value, response.getValue());
        assertEquals("created", response.getStatus());
        assertNull(response.getError());
    }
    
    @Test
    public void testCreateFoundResponse() {
        String key = "foundKey";
        String value = "foundValue";
        
        KeyValueResponse response = KeyValueResponse.found(key, value);
        
        assertEquals(key, response.getKey());
        assertEquals(value, response.getValue());
        assertNull(response.getStatus());
        assertNull(response.getError());
    }
    
    @Test
    public void testCreateErrorResponse() {
        String errorType = "key_not_found";
        String key = "missingKey";
        
        KeyValueResponse response = KeyValueResponse.error(errorType, key);
        
        assertEquals(key, response.getKey());
        assertEquals(errorType, response.getError());
        assertNull(response.getValue());
        assertNull(response.getStatus());
    }
    
    @Test
    public void testSettersAndGetters() {
        KeyValueResponse response = new KeyValueResponse();
        
        response.setKey("newKey");
        response.setValue("newValue");
        response.setStatus("updated");
        response.setError("validation_error");
        response.setMessage("Custom message");
        
        assertEquals("newKey", response.getKey());
        assertEquals("newValue", response.getValue());
        assertEquals("updated", response.getStatus());
        assertEquals("validation_error", response.getError());
        assertEquals("Custom message", response.getMessage());
    }
}
