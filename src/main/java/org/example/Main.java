package org.example;

import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class Main {

    static Scanner scan = new Scanner(System.in);

    static void main() throws IOException {

        //Exercise 1 - Print "Hello" on Screen and your name in next line
        IO.println("Hello");
        IO.println("Ragavi Gunasekaran");

        //Exercise 2 - Take input as year and print if its leap year or not
        int year = scan.nextInt();
        if ((year % 4) == 0) {
            IO.println("The year " + year + " is a leap year");
        } else {
            IO.println("The year " + year + " is not a leap year");
        }

        //Exercise 3 - Sum, Subract, multiplication and division of 2 numbers
        IO.println("10 + 20 = " + (10 + 20));
        IO.println("10 * 20 = " + (10 * 20));
        IO.println("10 / 2 = " + (10 / 2));
        IO.println("100 - 10 = " + (100 - 10));

        //Exercise 4 - Average of Three Numbers
        int a = 10;
        int b = 20;
        int c = 30;
        int average = (a + b + c) / 3;
        IO.println("(a + b + c) / 3 = " + average);

        //Exercise 5 - Ask Username and Print Hello
        IO.print("Enter your name: ");
        String name = scan.nextLine();
        IO.println("Hello " + name);

        //Exercise 6 - Arithmetic Operations from User Input
        int number1 = scan.nextInt();
        int number2 = scan.nextInt();
        int sum = number1 + number2;
        IO.println(number1 + " + " + number2 + " = " + sum);
        int number3 = scan.nextInt();
        int number4 = scan.nextInt();
        int sub = number3 - number4;
        IO.println(number3 + " - " + number4 + " = " + sub);
        int number5 = scan.nextInt();
        int number6 = scan.nextInt();
        int mul = number5 * number6;
        IO.println(number5 + " * " + number6 + " = " + mul);
        int number7 = scan.nextInt();
        int number8 = scan.nextInt();
        float div = number7 / number8;
        IO.println(number7 + " / " + number8 + " = " + div);

        //Exercise 7 - Convert Seconds to Hours : Minutes : Seconds
        IO.println("Enter seconds: ");
        int seconds = scan.nextInt();
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int remainingSeconds = seconds % 60;
        IO.println(hours + ":" + minutes + ":" + remainingSeconds);

        //Exercise 8 - Number Guessing Game
        Random rand = new Random();
        int number = rand.nextInt(500) + 1;
        int guess = 0;
        int attempts = 0;
        while (guess != number) {
            IO.print("Guess the number (1-500): ");
            guess = scan.nextInt();
            attempts++;
            if (guess < number) {
                IO.println("Your guess was too small");
            } else if (guess > number) {
                IO.println("Your guess was too big");
            } else {
                IO.println("Correct! You guessed in " + attempts + " attempts.");
            }
        }
    }
}

