/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// ===============================
// MESSAGE TEST CLASS
// MessageTest.java
// ===============================
package com.mycompany.registrationandlogin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    private Message message;

    @BeforeEach
    public void setUp() {

        message = new Message();

        // Populate arrays with test data (messages 1-4)

        // Test Message 1 - Sent
        String id1 = message.createMessageID();
        String hash1 = message.createMessageHash(id1, 0, "Did you get the cake?");
        message.addSentMessage(id1, hash1, "+27834557896",
                "Did you get the cake?");

        // Test Message 2 - Stored
        String id2 = message.createMessageID();
        String hash2 = message.createMessageHash(id2, 1,
                "Where are you? You are late! I have asked you to be on time.");
        message.addStoredMessage(id2, hash2, "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");

        // Test Message 3 - Disregarded
        message.addDisregardedMessage("Yohoooo, I am at your gate.");

        // Test Message 4 - Sent
        String id4 = message.createMessageID();
        String hash4 = message.createMessageHash(id4, 2,
                "It is dinner time !");
        message.addSentMessage(id4, hash4, "0838884567",
                "It is dinner time !");

        // Test Message 5 - Stored
        String id5 = message.createMessageID();
        String hash5 = message.createMessageHash(id5, 3,
                "Ok, I am leaving without you.");
        message.addStoredMessage(id5, hash5, "+27838884567",
                "Ok, I am leaving without you.");
    }

    // Test 1: Sent Messages array correctly populated
    @Test
    public void testSentMessagesArrayCorrectlyPopulated() {

        assertEquals(true,
                message.getSentMessages().contains(
                        "Did you get the cake?"),
                "Sent messages should contain 'Did you get the cake?'");

        assertEquals(true,
                message.getSentMessages().contains(
                        "It is dinner time !"),
                "Sent messages should contain 'It is dinner time !'");
    }

    // Test 2: Display the longest message
    @Test
    public void testDisplayLongestMessage() {

        String result = message.displayLongestMessage();

        assertEquals(true,
                result.contains(
                        "Where are you? You are late!"
                                + " I have asked you to be on time."),
                "Longest message should be the message 2 text");
    }

    // Test 3: Search for messageID (message 4 recipient)
    @Test
    public void testSearchByMessageID() {

        // Get the ID of message 4 (second sent message)
        String id4 = message.getMessageIDs().get(
                message.getSentMessages().indexOf(
                        "It is dinner time !"));

        String result = message.searchByMessageID(id4);

        assertEquals(true,
                result.contains("It is dinner time !"),
                "Search by ID should return 'It is dinner time !'");
    }

    // Test 4: Search all messages for recipient +27838884567
    @Test
    public void testSearchByRecipient() {

        String result = message.searchByRecipient("+27838884567");

        assertEquals(true,
                result.contains(
                        "Where are you? You are late!"
                                + " I have asked you to be on time."),
                "Should find message 2 for recipient +27838884567");

        assertEquals(true,
                result.contains("Ok, I am leaving without you."),
                "Should find message 5 for recipient +27838884567");
    }

    // Test 5: Delete a message using message hash (message 2)
    @Test
    public void testDeleteMessageByHash() {

        // Get hash for the stored message 2
        int storedIndex = message.getStoredMessages().indexOf(
                "Where are you? You are late!"
                        + " I have asked you to be on time.");

        // Stored messages hashes start after sent messages
        int hashIndex = message.getSentMessages().size() + storedIndex;
        String hash2 = message.getMessageHashes().get(hashIndex);

        String result = message.deleteMessageByHash(hash2);

        assertEquals(true,
                result.contains("successfully deleted"),
                "Delete by hash should confirm deletion");

        assertEquals(false,
                message.getStoredMessages().contains(
                        "Where are you? You are late!"
                                + " I have asked you to be on time."),
                "Message 2 should no longer be in stored messages");
    }

    // Test 6: Display report contains sent messages
    @Test
    public void testDisplayReport() {

        String report = message.displayReport();

        assertEquals(true,
                report.contains("Did you get the cake?"),
                "Report should include message 1");

        assertEquals(true,
                report.contains("It is dinner time !"),
                "Report should include message 4");

        assertEquals(true,
                report.contains("Message Hash"),
                "Report should include message hash label");

        assertEquals(true,
                report.contains("Recipient"),
                "Report should include recipient label");
    }
}

