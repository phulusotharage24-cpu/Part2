/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.class1;

/**
 *
 * @author User
 */
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

class Class1 {

    // save details of registered users
    static String storedUsername = "";
    static String storedPassword = "";
    static String storedFirstName = "";
    static String storedLastName = "";

    // Message Arrays
    static ArrayList<String[]> myMessages = new ArrayList<>();
    static ArrayList<String[]> storedMessages = new ArrayList<>();

    public static void main(String[] args) {

        //part1
        // ===== REGISTRATION =====
        try (Scanner scanner = new Scanner(System.in)) {
            //part1
            
            // ===== REGISTRATION =====
            System.out.println("=== REGISTRATION ===");
            
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine();
            
            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine();
            
            System.out.print("Enter username (max 5 chars, must include _): ");
            String username = scanner.nextLine();
            
            System.out.print("Enter password (min  chars, capital, number, special char): ");
            String password = scanner.nextLine();
            
            System.out.print("Enter cell phone number (+27XXXXXXXXX): ");
            String cellPhone = scanner.nextLine();
            
            String result = registerUser(username, password, cellPhone, firstName, lastName);
            
            System.out.println("\n" + result);
            
            if (!result.contains("successful")) {
                System.out.println("Registration not successful. Restart program.");
                return;
            }
            
            // ===== LOGIN =====
            boolean isLoggedIn = false;
            
            while (!isLoggedIn) {
                
                System.out.println("\n=== LOGIN ===");
                
                System.out.print("Enter username: ");
                String loginUsername = scanner.nextLine();
                
                System.out.print("Enter password: ");
                String loginPassword = scanner.nextLine();
                
                if (loginUser(loginUsername, loginPassword)) {
                    
                    System.out.println("Successful login! Welcome "
                            + storedFirstName + " " + storedLastName);
                    
                    isLoggedIn = true;
                    
                    // part2
                    
                    // ===== QUICKCHAT =====
                    System.out.println("\nWelcome to QuickChat.");
                    
                    System.out.print("How many messages do you want to send? ");
                    int totalMessages = scanner.nextInt();
                    scanner.nextLine();
                    
                    int sentCount = 0;
                    int option;
                    
                    do {
                        
                        System.out.println("\nEnter an option:");
                        System.out.println("1) Send Messages");
                        System.out.println("2) Show recently sent messages");
                        System.out.println("3) Quit");
                        
                        System.out.print("Enter option: ");
                        option = scanner.nextInt();
                        scanner.nextLine();
                        
                        switch (option) {
                            
                            case 1:
                                
                                if (sentCount < totalMessages) {
                                    
                                    // Recipient number
                                    System.out.print("Enter recipient number: ");
                                    String recipient = scanner.nextLine();
                                    
                                    // Validate phone number
                                    if (!recipient.matches("^\\+27\\d{9}$")) {
                                        System.out.println("Incorrectly formatted cellphone number");
                                        break;
                                    }
                                    
                                    // Message
                                    System.out.print("Enter your message: ");
                                    String message = scanner.nextLine();
                                    
                                    // Check message length
                                    if (message.length() > 250) {
                                        System.out.println("Please enter a message under 250 characters.");
                                        break;
                                    }
                                    
                                    // Generate Message ID
                                    Random rand = new Random();
                                    int messageID = rand.nextInt(1000000);
                                    
                                    // build message hash
                                    String hash = recipient.substring(0, 2).toUpperCase()
                                            + ":" + (sentCount + 1)
                                            + ":" + message.substring(0, 2).toUpperCase();
                                    
                                    // save message information
                                    String[] msgData = {
                                        String.valueOf(messageID),
                                        recipient,
                                        message,
                                        hash
                                    };
                                    
                                    // Message choose
                                    System.out.println("\nChoose an option:");
                                    System.out.println("1) Send Message");
                                    System.out.println("2) Delete Message");
                                    System.out.println("3) Save Message");
                                    
                                    int messageChoice = scanner.nextInt();
                                    scanner.nextLine();
                                    
                                    if (messageChoice == 1) {
                                        
                                        myMessages.add(msgData);
                                        
                                        sentCount++;
                                        
                                        System.out.println("\nMessage sent successfully.");
                                        System.out.println("Message ID: " + messageID);
                                        System.out.println("Message Hash: " + hash);
                                        System.out.println("Messages Sent: " + sentCount);
                                        
                                    } else if (messageChoice == 2) {
                                        
                                        System.out.println("Message ignored.");
                                        
                                    } else if (messageChoice == 3) {
                                        
                                        storedMessages.add(msgData);
                                        
                                        System.out.println("Message successfully stored.");
                                        
                                    } else {
                                        
                                        System.out.println("Invalid option.");
                                    }
                                    
                                } else {
                                    
                                    System.out.println("You've reached your message limit.");
                                }
                                
                                break;
                                
                            case 2:
                                
                                if (myMessages.isEmpty()) {
                                    
                                    System.out.println("No messages sent.");
                                    
                                } else {
                                    
                                    System.out.println("\n=== SENT MESSAGES ===");
                                    
                                    for (String[] message : myMessages) {
                                        
                                        System.out.println("Message ID: " + message[0]);
                                        System.out.println("Recipient: " + message[1]);
                                        System.out.println("Message: " + message[2]);
                                        System.out.println("Hash: " + message[3]);
                                        System.out.println();
                                    }
                                }
                                
                                break;
                                
                            case 3:
                                
                                System.out.println("Good bye!");
                                break;
                                
                            default:
                                
                                System.out.println("Wrong option");
                        }
                        
                    } while (option != 3);
                    
                } else {
                    
                    System.out.println("Login failed! Try again.\n");
                }
            }
        }
    }

    // look into username
    public static boolean checkUserName(String username) {

        return username.length() <= 5 && username.contains("_");
    }

    // look into password complexity
    public static boolean checkPasswordComplexity(String password) {

        return password.matches("^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$");
    }

    // look into cellphone number
    public static boolean checkCellPhoneNumber(String cellPhone) {

        return cellPhone.matches("^\\+27\\d{9}$");
    }

    // Register user
    public static String registerUser(String username, String password,
                                      String cellPhone, String firstName,
                                      String lastName) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password does not meet complexity requirements.";
        }

        if (!checkCellPhoneNumber(cellPhone)) {
            return "Cell phone number incorrectly formatted.";
        }

        storedUsername = username;
        storedPassword = password;
        storedFirstName = firstName;
        storedLastName = lastName;

        return "User registered successfully.";
    }

    // Login user
    public static boolean loginUser(String username, String password) {

        return username.equals(storedUsername)
                && password.equals(storedPassword);
    }
}