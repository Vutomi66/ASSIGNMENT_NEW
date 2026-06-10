/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment;
import java.util.Scanner;
/**
 *
 * @author Vutomi
 */
public class LOGIN {
    Scanner input = new Scanner(System.in);
    
    private String registeredUserName;
    private String registeredPassword;
    private String registeredCellPhone;
    private String firstName;
    private String lastName;
    
public boolean checkUserName(String userName){
    return userName.contains("_") && userName.length() <= 5;
}  
public boolean checkPasswordComplexity(String password){
    if(password.length() < 8) return false;
    
    boolean hasUpper = false;
    boolean hasDigit = false;
    boolean hasSpecial = false;
    for(char c : password.toCharArray()){
        if(Character.isUpperCase(c)) hasUpper = true;
        else if(Character.isDigit(c)) hasDigit = true;
        else if(Character.isLetterOrDigit(c)) hasSpecial = true;
    }
    return hasUpper && hasDigit && hasSpecial;
}
public boolean checkCellPhoneNumber(String cellPhone){
    return cellPhone.matches("^\\+27[0-9]{9}$");
}
public String registerUser(String userName, String password, String cellPhone){
    if(!checkUserName(userName)){
        return "Username is not correctly formatted.";
    }
    if(!checkPasswordComplexity(password)){
        return "Password is not correctly formatted";
    }
    if(!checkCellPhoneNumber(cellPhone)){
        return "cell Phone Number is incorrectly formatted.";
    }
    this.registeredCellPhone = cellPhone;
    this.registeredPassword = password;
    this.registeredUserName = userName;
    
    return "username successfully captured.\n" 
            + "Password successfully captured.\n" 
            + "cell phone number successfully added.";
}
public boolean loginUser(String userName, String password){
        return userName.equals(registeredUserName) && password.equals(registeredPassword);
    }
public String returnLogininStatus(String userName, String password){
    if(loginUser(userName, password)){
        return "welcome" + firstName + " " + lastName + "is ia great to see you again.";
    }else{
        return " username or password id incorrect, please try again.";
    }
}

public String getRegisteredUserName(){
    return registeredUserName;
}
public String getRegisteredPassword(){
    return registeredPassword;
}
public String getRegisteredCellPhone(){
    return registeredCellPhone;
}

    void put(String messageHash, String messageHash0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


}
