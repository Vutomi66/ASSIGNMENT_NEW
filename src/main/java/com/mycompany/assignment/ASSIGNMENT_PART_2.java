/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.assignment;

import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author Vutomi
 */
public class ASSIGNMENT_PART_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LOGIN msg = new LOGIN();
        
        ArrayList<LOGIN> messages = new ArrayList<>();
        //Assumming login is successful for this task
        boolean loginIn = true;
        int totalMessages = 0;
        int maxMessages = 0;
        int menuOption = input.nextInt();
        
        System.out.println("===QuickChat Login===");
        System.out.println("How many messages do you wish to enter?: ");
        input.nextLine();
        
        if(loginIn){
 
            
            int option = 0;
        do{
            System.out.println("\n1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Quit");
            option = input.nextInt();
            
        switch(option){
            case 1:
                sendMessages(input);
                break;
            case 2:
                System.out.println("Coming Soon.");
                break;
            case 3:
                System.out.println("Exiting Program.");
                break;
            default:
                System.out.println("Invalid option.");
        }
    }while(option != 3);     
        }else{
            System.out.println("Login failed.");
        }
     input.close();
    }
    private static void sendMessages(Scanner input) {
        System.out.println("How many messages go you want to send? ");
        int num = input.nextInt();
        input.nextLine();
        
        
        for(int i = 0; i < num; i++){
            System.out.print("Enter recipient number: ");
            String recipientCell = input.nextLine();
            System.out.print("Enter message: ");
            String messageText = input.nextLine();
            
            System.out.println("1. Send Message\n2. Disregard Message\n3. Store Message");
            int choice = input.nextInt();
            input.nextLine();
            
        
        }
    }
    
}
