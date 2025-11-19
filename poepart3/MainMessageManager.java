/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poepart3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MainMessageManager {
    public static class Message {
        public String id;
        public String sender;
        public String recipient;
        public String content;
        public String flag;

        public Message(String id, String sender, String recipient, String content, String flag) {
            this.id = id;
            this.sender = sender;
            this.recipient = recipient;
            this.content = content;
            this.flag = flag;
        }

        public int getLength() {
            return content.length();
        }

        public String getHash() {
            return Integer.toHexString(content.hashCode());
        }
    }

    private List<Message> messages = new ArrayList<>();

    public void addMessage(Message msg) {
        messages.add(msg);
    }

    public List<Message> getAllMessages() {
        return messages;
    }

    public void displaySendersAndRecipients() {
        for (Message msg : messages) {
            if (msg.flag.equalsIgnoreCase("Sent")) {
                System.out.println("Sender: " + msg.sender + ", Recipient: " + msg.recipient);
            }
        }
    }

    public void displayLongestMessage() {
        Message longest = null;
        for (Message msg : messages) {
            if (longest == null || msg.getLength() > longest.getLength()) {
                longest = msg;
            }
        }
        if (longest != null) {
            System.out.println("ID: " + longest.id + ", Content: " + longest.content);
        }
    }

    public void searchByMessageID(String id) {
        for (Message msg : messages) {
            if (msg.id.equals(id)) {
                System.out.println("Found: " + msg.content);
                return;
            }
        }
        System.out.println("Message ID not found.");
    }

    public void deleteByHash(String hash) {
        Iterator<Message> iterator = messages.iterator();
        while (iterator.hasNext()) {
            Message msg = iterator.next();
            if (msg.getHash().equals(hash)) {
                iterator.remove();
                System.out.println("Deleted message: " + msg.content);
                return;
            }
        }
        System.out.println("No message found with hash: " + hash);
    }

    public void displayReport() {
        for (Message msg : messages) {
            if (msg.flag.equalsIgnoreCase("Sent")) {
                System.out.println("ID: " + msg.id + ", Content: " + msg.content);
            }
        }
    }
}
