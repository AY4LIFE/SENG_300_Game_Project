package ca.ucalgary.seng300;

import java.lang.reflect.Field;
import java.net.ServerSocket;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class CentralServerTest {
    private CentralServer server;

    @BeforeEach
    void setUp(){
        server = new CentralServer();
    }

    /**
     * Helper for reflection
     * Changes a private field in CentralServer
     * Need this helper function for private fields like serverIP and serverSocket
     * Had help from chatGpt on how to access these fields, these fields have no setters
     */
    private void setField(String fieldName, Object value){
        try{
            Field field = CentralServer.class.getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(server, value);
        }catch(Exception e){
            throw new RuntimeException("Error setting field " + fieldName);
        }
    }

    /**
     * Tests that getServerIP returns null when no IP has been set
     */
    @Test
    void getServerIPReturnsNullInitially(){
        assertNull(server.getServerIP());
    }

    /**
     * Tests that getServerIP returns the correct IP when assigned one
     */
    @Test
    void getServerIPReturnsCorrectIp(){
        setField("serverIP", "192.168.0.10");
        assertEquals("192.168.0.10", server.getServerIP());
    }

    /**
     * Tests that getServerIP correctly rejects empty string as a valid server IP
     */
    @Test
    void getServerIPRejectsEmptyString(){
        setField("serverIP", "");
        assertNotEquals("", server.getServerIP());
    }
}
