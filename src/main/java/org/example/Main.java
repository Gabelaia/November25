package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("შეიყვანე ნებისმიერ რიცხვი, თუ შეიყვან 0 -ს პროცესი დასრულდება");
        int number = scanner.nextInt();

        if (number != 0) {
            System.out.println("თქვენ შეიყვანეთ " + number);
            number = scanner.nextInt();
        } else {
            System.out.println("თქვენ შეიყვანეთ " + number + " და პროცესი დასრულდა");
            scanner.close();
        }
    }
}