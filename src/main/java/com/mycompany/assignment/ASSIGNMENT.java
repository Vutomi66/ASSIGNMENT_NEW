/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.assignment;

/**
 *
 * @author Vutomi
 */
import java.util.Scanner;
public class ASSIGNMENT {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LOGIN msg = new LOGIN();
        
    System.out.println(" Welcome to QuickChat");    
        //Registration(Part 1)
    while(true){
    System.out.println(" Enter your first name: ");
        String firstName = input.nextLine().trim();
    System.out.println("Enter your last name: ");
        String lastName = input.nextLine().trim();
    if(msg.checkUserName(lastName)){
        System.out.println("Welcome" + firstName + lastName + "it is great to see you again.");
        continue;
    }else{
       // System.out.println("Username is incorrect try again");
        break;
    }
    }   
        
    System.out.println("\n Registration ");
        String registerResult = "";
        while(true){
        if(!registerResult.contains("successfully captured")){
            System.out.println("Username (contains '_', max 5 chars): ");
            String userName = input.nextLine();
            System.out.println("Password (>=8 chars, capital, number, special char): ");
            String password = input.nextLine();
            System.out.println("cell number (e.g. +27760105764): "); 
            String cell = input.nextLine();
            break; 
            
        }else{
            System.out.println("Make sure everything is correctly formatted.");
            break;
        }
        
        }
        input.close();
          
        }
    
    }

