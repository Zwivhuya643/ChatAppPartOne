/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapppartone;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class ChatAppPartOne {
  public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Login login = new Login();

        // Registration
        System.out.println("=== REGISTER ===");

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        login.setNames(firstName, lastName);

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter cell number (+27...): ");
        String cell = scanner.nextLine();

        String registerMessage = login.registerUser(username, password, cell);
        System.out.println(registerMessage);

        // Login
        System.out.println("\n=== LOGIN ===");

        System.out.print("Enter username: ");
        String loginUser = scanner.nextLine();

        System.out.print("Enter password: ");
        String loginPass = scanner.nextLine();

        boolean status = login.loginUser(loginUser, loginPass);
        System.out.println(login.returnLoginStatus(status));
    }
}
