
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

//REFERENCES
//Youtube tutorial used for JUnit test structure: Coding with John 'Java Unit Testing with JUnit - Tutorial.' https://youtu.be/vZm0lHciFsQ?si=8Gk_6ZSznxI7OFaP
//IIE PROG5121, (2026)
//GeeksForGeeks (2024)

package com.mycompany.messengerapp;

import java.util.regex.Pattern;


public class Login {
    
    private String registeredUsername;
    private String registeredPassword;
    private String registeredCellPhone;
    
    
    //Checks if username contains "_" and is <= 5 characters.
    public boolean checkUserName(String username){
        return username != null && username.contains("_") && username.length() <=5;
    }
    
    //Checks password: >=8 chars, 1 uppercase, 1 digit, 1 special character.
    
    public boolean checkPasswordComplexity(String password){
        if(password == null || password.length()<8)return false;
        
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (char ch : password.toCharArray()){
            if (Character.isUpperCase(ch)) hasUpper = true;
            if (Character.isDigit(ch)) hasDigit = true;
            if (Character.isLetterOrDigit(ch))hasSpecial = true;
        }    
        return hasUpper && hasDigit && hasSpecial;
        }

      
       // Cell phone checker using regex (South African international format).
       // Reference: Standard SA mobile number format (+27 followed by 9 digits).
       // Test data matches:+27845721087
       
       public boolean checkCellPhoneNumber(String cellPhone){
           //Sourced from: GeeksforGeeks. (2024) 'How to validate a phone number in Java using regex?'
           // Accessed: 11 April 2026
           if (cellPhone == null) return false;
           Pattern pattern = Pattern.compile("^\\+27\\d{9}$");
           return pattern.matcher(cellPhone).matches();
       }
//

public String registerUser(String username, String password, String cellPhone){
    if (checkUserName(username)){
        return "Username is not correctly formatted; please make sure that your username contains an underscore and is no more than five characters in length.";
    }
    if (checkPasswordComplexity(password)){
        return "Cell number is incorrectly formatted";
    }
    if (checkCellPhoneNumber(cellPhone)){
        return "Cell number is incorrectly formatted.";
    }


//

this.registeredUsername = username;
this.registeredPassword = password;
this.registeredCellPhone = cellPhone;

return "Username successfully captured.";
}
 //

public boolean loginUser(String username, String password){
    if (registeredUsername == null) return false;
    return registeredUsername.equals(username) && registeredPassword.equals(password);
}
//
public String returnLoginStatus(boolean loggedIn, String username){
if (loggedIn){
   return "Welcome "+ username + " it is great to see you again.";
}else{
   return "username or incorrect password";
   }
  }


    
}
    
    