/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poepart3;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainMessageManagerTest {

    private MainMessageManager manager;

    @BeforeEach
    public void setUp() {
        manager = new MainMessageManager();
        manager.addMessage(new MainMessageManager.Message("MSG001", "Alice", "+27838884567", "Did you get the cake?", "Sent"));
        manager.addMessage(new MainMessageManager.Message("MSG002", "Bob", "+27838884567", "Where are you? You are late! I have asked you to be on time.", "Sent"));
        manager.addMessage(new MainMessageManager.Message("MSG003", "Charlie", "+27838884567", "You are late!", "Stored"));
    }

    @Test
    public void testAddMessage() {
        int initialSize = manager.getAllMessages().size();
        manager.addMessage(new MainMessageManager.Message("MSG004", "Dana", "+27838884567", "Dinner time!", "Sent"));
        assertEquals(initialSize + 1, manager.getAllMessages().size());
    }

    @Test
    public void testGetAllMessages() {
        List<MainMessageManager.Message> messages = manager.getAllMessages();
        assertEquals(3, messages.size());
    }

    @Test
    public void testSearchByMessageIDFound() {
        manager.searchByMessageID("MSG002"); // Should print the message
        assertTrue(manager.getAllMessages().stream().anyMatch(m -> m.id.equals("MSG002")));
    }

    @Test
    public void testDeleteByHash() {
        String hash = Integer.toHexString("Where are you? You are late! I have asked you to be on time.".hashCode());
        manager.deleteByHash(hash);
        assertFalse(manager.getAllMessages().stream().anyMatch(m -> m.getHash().equals(hash)));
    }

    @Test
    public void testDisplayLongestMessage() {
        MainMessageManager.Message longest = manager.getAllMessages().stream()
                .max((a, b) -> Integer.compare(a.getLength(), b.getLength()))
                .orElse(null);
        assertNotNull(longest);
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest.content);
    }

    @Test
    public void testDisplayReport() {
        List<MainMessageManager.Message> sentMessages = manager.getAllMessages().stream()
                .filter(m -> m.flag.equalsIgnoreCase("Sent"))
                .toList();
        assertEquals(2, sentMessages.size());
    }
}
