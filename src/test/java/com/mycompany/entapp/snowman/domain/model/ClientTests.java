package com.mycompany.entapp.snowman.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClientTests {

    @Test
    void testClientCreation() {
        Client client = new Client();
        client.setName("Test Client");
        
        assertNotNull(client);
        assertEquals("Test Client", client.getName());
    }

    @Test
    void testClientEquality() {
        Client client1 = new Client();
        client1.setId(1L);
        client1.setName("Test Client");

        Client client2 = new Client();
        client2.setId(1L);
        client2.setName("Test Client");

        assertEquals(client1, client2);
        assertEquals(client1.hashCode(), client2.hashCode());
    }
}
