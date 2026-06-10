/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment;

import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Vutomi
 */
public class MESSAGE {
    Scanner input = new Scanner(System.in);
    private String messageId;
    private int messageNumber;
    private String recipientCell;
    private String messageText;
    private String messageHash;
    private String flag; // sent, stored, disregard
    private static int totalMessages = 0;
    
    private static ArrayList<MESSAGE> sentMessages = new ArrayList<>();
    private static ArrayList<MESSAGE> storeMessages = new ArrayList<>();
    private static ArrayList<MESSAGE> disregardedMessages = new ArrayList<>();
    private static ArrayList<String> messageHashes = new ArrayList<>();
    private static ArrayList<String> messageIDs = new ArrayList<>();
    
    public MESSAGE(int messageNumber, String recipientCell, String messageText){
        this.recipientCell = recipientCell;
        this.messageText = messageText;
        this.messageHash = messageHash;
        this.messageNumber = messageNumber;
    }
    private String generateMessageId(){
        Random input = new Random();
        long id = (long)(input.nextDouble() * 9000000000L) + 1000000000L;
        return String.valueOf(id).substring(0, 10);
    }
    
    public boolean checkMessageId(){
        return messageId != null && messageId.length() <= 10;
    }
    
    public String checkRecipientCell(){
        if(recipientCell != null 
                && recipientCell.startsWith("+") 
                && recipientCell.length() <= 13){
            return "Cellphone number successfully captured.";
        }
        return "Cellphone number is incorrectly.";
    }
    public String checkMessageLength(){
        if(messageText.length() <= 250){
            return "Message readt to send.";
        }
        int excess = messageText.length() - 250;
        return "Message exceeds 250 characters by " + excess + "please reduce size.";
    }
    
    public String createMessageHash(){
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0].replaceAll("[^a-zA-Z0-9]", "");
        String lastWord = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");
        String hashId = String.format("%02d", messageNumber);
        return (hashId + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
    }
    
    public String sentMessage(int choice){
        switch (choice){
            case 1:
                flag = "Sent";
                sentMessages.add(this);
                messageHashes.add(this.messageHash);
                messageIDs.add(this.messageId);
                totalMessages++;
                return "Message successfully sent.";
            case 2:
                flag = "Disregard";
                disregardedMessages.add(this);
                return "Press 0 to delete the message.";
            case 3:
                flag = "stored";
                storeMessages.add(this);
                messageHashes.add(this.messageHash);
                messageIDs.add(this.messageId);
                return "Message successfully stored.";
            default:
                return "Invalid option. Message not processed.";
        }
    }
    
    public static String printMessages(){
        if(sentMessages.isEmpty()) return " No messages have been sent.";
        StringBuilder sb = new StringBuilder("\n=== Sent Messages===\n");
        for(MESSAGE Message : sentMessages){
            sb.append("Message ID : ").append(Message.messageId).append("\n");
            sb.append("MessageHash : ").append(Message.messageHash).append("\n");
            sb.append("Recipient : ").append(Message.recipientCell).append("\n");
            sb.append("Message : ").append(Message.messageText).append("\n");
            sb.append("------\n");
        }
        return sb.toString();
    }
    
    public static int returnTotalMessages(){
        return totalMessages;
    }
    
    public void storeMessage() throws IOException{
        LOGIN msg = new LOGIN();
        msg.put("MessageId", messageId);
        msg.put("MessageHash", messageHash);
        msg.put("Recipient", recipientCell);
        msg.put("messageText", messageText);
        
        try(FileWriter file = new FileWriter("message.gnObj", true)){
            file.write(msg.toString() + "\n");
        }catch(Exception e){
            System.out.println("Error saving message: " + e.getMessage());
        }
    }
    
    public String getMessageId(){ return messageId;}
    public String getMessageHash(){ return messageHash;}
    public String getMessageText(){ return messageText;}
    
}
