/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.registrationandlogin;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Random;
import java.util.ArrayList;

public class Message {

    // Variables
    private String messageID;
    private String recipient;
    private String message;
    private String messageHash;

    // Part 3 - Arrays
    private ArrayList<String> sentMessages = new ArrayList<>();
    private ArrayList<String> disregardedMessages = new ArrayList<>();
    private ArrayList<String> storedMessages = new ArrayList<>();
    private ArrayList<String> messageHashes = new ArrayList<>();
    private ArrayList<String> messageIDs = new ArrayList<>();
    private ArrayList<String> recipients = new ArrayList<>();

    // Counter
    private int totalMessages = 0;

    // Create Message ID
    public String createMessageID() {

        Random random = new Random();
        long number = 1000000000L
                + (long)(random.nextDouble() * 9000000000L);
        messageID = String.valueOf(number);
        return messageID;
    }

    // Check recipient number
    public boolean checkRecipientCell(String recipient) {

        return recipient.matches("^\\+27\\d{9}$");
    }

    // Create Message Hash
    public String createMessageHash(
            String messageID,
            int messageNumber,
            String messageText) {

        String[] words = messageText.split(" ");
        String firstWord = words[0].toUpperCase();
        String lastWord =
                words[words.length - 1].toUpperCase();
        String firstTwoNumbers =
                messageID.substring(0, 2);

        messageHash = firstTwoNumbers
                + ":"
                + messageNumber
                + ":"
                + firstWord
                + lastWord;

        return messageHash;
    }

    // Store message into JSON file
    public void storeMessage(
            String messageID,
            String messageHash,
            String recipient,
            String message) {

        try {

            FileWriter writer =
                    new FileWriter("storedMessages.json", true);
            writer.write("{\n");
            writer.write("\"MessageID\":\""
                    + messageID + "\",\n");
            writer.write("\"MessageHash\":\""
                    + messageHash + "\",\n");
            writer.write("\"Recipient\":\""
                    + recipient + "\",\n");
            writer.write("\"Message\":\""
                    + message + "\"\n");
            writer.write("}\n");
            writer.close();

        } catch (Exception e) {

            System.out.println("Error saving message");
        }
    }

    // Display message details
    public void printMessage(
            String messageID,
            String hash,
            String recipient,
            String messageText) {

        System.out.println("\n===== MESSAGE DETAILS =====");
        System.out.println("Message ID: " + messageID);
        System.out.println("Message Hash: " + hash);
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + messageText);
    }

    // Count sent messages
    public void sentMessage() {
        totalMessages++;
    }

    // Return total messages
    public int returnTotalMessages() {
        return totalMessages;
    }

    // ===============================
    // PART 3 - ARRAY METHODS
    // ===============================

    // Add to sent messages array
    public void addSentMessage(
            String msgID,
            String hash,
            String recip,
            String msg) {

        sentMessages.add(msg);
        messageHashes.add(hash);
        messageIDs.add(msgID);
        recipients.add(recip);
        totalMessages++;
    }

    // Add to disregarded messages array
    public void addDisregardedMessage(String msg) {

        disregardedMessages.add(msg);
    }

    // Add to stored messages array
    public void addStoredMessage(
            String msgID,
            String hash,
            String recip,
            String msg) {

        storedMessages.add(msg);
        messageHashes.add(hash);
        messageIDs.add(msgID);
        recipients.add(recip);
    }

    // Read JSON file and populate stored messages array
    public void readStoredMessagesFromFile() {

        storedMessages.clear();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("storedMessages.json"));

            String line;
            String currentID = "";
            String currentHash = "";
            String currentRecipient = "";
            String currentMessage = "";

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.contains("\"MessageID\"")) {

                    currentID = line
                            .replace("\"MessageID\":\"", "")
                            .replace("\",", "")
                            .trim();

                } else if (line.contains("\"MessageHash\"")) {

                    currentHash = line
                            .replace("\"MessageHash\":\"", "")
                            .replace("\",", "")
                            .trim();

                } else if (line.contains("\"Recipient\"")) {

                    currentRecipient = line
                            .replace("\"Recipient\":\"", "")
                            .replace("\",", "")
                            .trim();

                } else if (line.contains("\"Message\"")) {

                    currentMessage = line
                            .replace("\"Message\":\"", "")
                            .replace("\"", "")
                            .trim();

                } else if (line.equals("}")) {

                    storedMessages.add(currentMessage);

                    if (!messageIDs.contains(currentID)) {

                        messageIDs.add(currentID);
                        messageHashes.add(currentHash);
                        recipients.add(currentRecipient);
                    }
                }
            }

            reader.close();

        } catch (Exception e) {

            System.out.println(
                    "No stored messages file found.");
        }
    }

    // Display sender and recipient of all stored messages
    public String displaySendersAndRecipients() {

        if (storedMessages.isEmpty()) {

            return "No stored messages.";
        }

        StringBuilder result = new StringBuilder();
        result.append("\n===== STORED MESSAGE SENDERS & RECIPIENTS =====\n");

        for (int i = 0; i < storedMessages.size(); i++) {

            result.append("Message ").append(i + 1).append(":\n");
            result.append("Recipient: ").append(recipients.get(i)).append("\n");
            result.append("Message: ").append(storedMessages.get(i)).append("\n");
        }

        return result.toString();
    }

    // Display the longest stored message
    public String displayLongestMessage() {

        if (sentMessages.isEmpty() && storedMessages.isEmpty()) {

            return "No messages available.";
        }

        ArrayList<String> allMessages = new ArrayList<>();
        allMessages.addAll(sentMessages);
        allMessages.addAll(storedMessages);

        String longest = allMessages.get(0);

        for (String msg : allMessages) {

            if (msg.length() > longest.length()) {

                longest = msg;
            }
        }

        return "Longest Message: " + longest;
    }

    // Search for a message by ID and display recipient and message
    public String searchByMessageID(String searchID) {

        for (int i = 0; i < messageIDs.size(); i++) {

            if (messageIDs.get(i).equals(searchID)) {

                return "Recipient: " + recipients.get(i)
                        + "\nMessage: "
                        + (i < sentMessages.size()
                        ? sentMessages.get(i)
                        : storedMessages.get(
                                i - sentMessages.size()));
            }
        }

        return "Message ID not found.";
    }

    // Search all messages for a particular recipient
    public String searchByRecipient(String searchRecipient) {

        StringBuilder result = new StringBuilder();

        ArrayList<String> allMessages = new ArrayList<>();
        allMessages.addAll(sentMessages);
        allMessages.addAll(storedMessages);

        for (int i = 0; i < recipients.size(); i++) {

            if (recipients.get(i).equals(searchRecipient)
                    && i < allMessages.size()) {

                result.append(allMessages.get(i)).append("\n");
            }
        }

        if (result.length() == 0) {

            return "No messages found for recipient: "
                    + searchRecipient;
        }

        return result.toString().trim();
    }

    // Delete a message using the message hash
    public String deleteMessageByHash(String hash) {

        for (int i = 0; i < messageHashes.size(); i++) {

            if (messageHashes.get(i).equals(hash)) {

                String deletedMsg = "";

                if (i < sentMessages.size()) {

                    deletedMsg = sentMessages.get(i);
                    sentMessages.remove(i);

                } else {

                    int storedIndex = i - sentMessages.size();
                    deletedMsg = storedMessages.get(storedIndex);
                    storedMessages.remove(storedIndex);
                }

                messageHashes.remove(i);
                messageIDs.remove(i);
                recipients.remove(i);

                return "Message: \""
                        + deletedMsg
                        + "\" successfully deleted.";
            }
        }

        return "Hash not found. Message not deleted.";
    }

    // Display full report of all sent messages
    public String displayReport() {

        if (sentMessages.isEmpty()) {

            return "No sent messages to display.";
        }

        StringBuilder report = new StringBuilder();
        report.append("\n===== MESSAGE REPORT =====\n");

        for (int i = 0; i < sentMessages.size(); i++) {

            report.append("\nMessage ").append(i + 1).append(":\n");
            report.append("Message Hash: ")
                    .append(i < messageHashes.size()
                            ? messageHashes.get(i) : "N/A")
                    .append("\n");
            report.append("Recipient: ")
                    .append(i < recipients.size()
                            ? recipients.get(i) : "N/A")
                    .append("\n");
            report.append("Message: ")
                    .append(sentMessages.get(i))
                    .append("\n");
        }

        return report.toString();
    }

    // Getters for arrays (used in unit tests)
    public ArrayList<String> getSentMessages() {
        return sentMessages;
    }

    public ArrayList<String> getDisregardedMessages() {
        return disregardedMessages;
    }

    public ArrayList<String> getStoredMessages() {
        return storedMessages;
    }

    public ArrayList<String> getMessageHashes() {
        return messageHashes;
    }

    public ArrayList<String> getMessageIDs() {
        return messageIDs;
    }

    public ArrayList<String> getRecipients() {
        return recipients;
    }
}

