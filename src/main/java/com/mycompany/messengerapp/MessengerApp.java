/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.messengerapp;


import java.util.Scanner;
public class MessengerApp {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Login login = new Login();
        
        System.out.println("=== QUICKCHAT REGISTRATION ===");
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        System.out.print("Enter cellphone number: ");
        String cellphone = scanner.nextLine();
        
        String result = login.registerUser(username, password, cellphone);
        System.out.println("\n" + result);
        
        if (result.contains("The user has been registered successfully")){
            System.out.println("\n=== LOGIN ===");
            System.out.print("Enter username: ");
            String loginUser = scanner.nextLine();
            
            System.out.print("Enter password: ");
            String loginPass = scanner.nextLine();
            
            boolean success = login.loginUser(username, password);
            String message = login.returnLoginStatus(success, username);
            System.out.println("\n" + message);
            
        }
        scanner.close();
    }
}
