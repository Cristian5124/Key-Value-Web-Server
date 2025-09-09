package edu.escuelaing.arep.common;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 * Test para las utilidades HTTP
 */
public class HttpUtilsTest {
    
    @Test
    public void testExtractPath() {
        String url1 = "/setkv";
        assertEquals("/setkv", HttpUtils.extractPath(url1));
        
        String url2 = "/getkv?key=mykey";
        assertEquals("/getkv", HttpUtils.extractPath(url2));
        
        String url3 = "/";
        assertEquals("/", HttpUtils.extractPath(url3));
    }
    
    @Test
    public void testValidateKey() {
        assertTrue(HttpUtils.isValidKey("validKey"));
        assertTrue(HttpUtils.isValidKey("  spaced  "));
        
        assertFalse(HttpUtils.isValidKey(null));
        assertFalse(HttpUtils.isValidKey(""));
        assertFalse(HttpUtils.isValidKey("   "));
    }
    
    @Test
    public void testValidateValue() {
        assertTrue(HttpUtils.isValidValue("validValue"));
        assertTrue(HttpUtils.isValidValue(""));
        assertTrue(HttpUtils.isValidValue("  "));
        
        assertFalse(HttpUtils.isValidValue(null));
    }
}
