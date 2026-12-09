
package my;

import java.util.Scanner;

public class Info {

    public static void main(String args[]) {

        // Create Scanner object to accept input from the user
        Scanner sc = new Scanner(System.in);

        // Display message and accept user's information
        System.out.println("Type Your Info:");
        String name = sc.nextLine();

        // Display the entered information
        System.out.println("-----------------------");
        System.out.println("Your Info : " + name);


        // Q1: Accept a number and if it is even, find its square

        int num = 6; // Declare and initialize a number

        // Check whether the number is even
        if (num % 2 == 0) {

            // Calculate the square of the number
            int square = num * num;

            // Display the square
            System.out.println("Q1. Square = " + square);
        }


        // Q2: Accept a number from the user
        // If the number is positive, find its cube
        // If the number is negative or zero, find its square

        int n;

        // Accept number from user
        System.out.println("Q2. Enter number:");
        n = sc.nextInt();

        // Check whether number is positive
        if (n > 0) {

            // Calculate and display cube
            System.out.println("Cube = " + (n * n * n));
        }
        else {

            // Calculate and display square
            System.out.println("Square = " + (n * n));
        }


        // Q3: Accept a number and check whether it is
        // Positive, Negative or Neutral (Zero)

        int num1;

        // Accept number from user
        System.out.print("Q3. Enter a number: ");
        num1 = sc.nextInt();

        // Check whether number is positive
        if (num1 > 0) {
            System.out.println("Positive");
        }

        // Check whether number is negative
        else if (num1 < 0) {
            System.out.println("Negative");
        }

        // If both conditions are false, number is zero
        else {
            System.out.println("Neutral");
        }


        // Q4: Accept marks of 5 subjects and calculate
        // Total, Percentage and Grade

        int a, b, c, d, e, total;
        double per;

        // Accept marks of five subjects from user
        System.out.println("Q4. Enter marks of 5 subjects:");

        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        d = sc.nextInt();
        e = sc.nextInt();

        // Calculate total marks
        total = a + b + c + d + e;

        // Calculate percentage
        per = total / 5.0;

        // Display total and percentage
        System.out.println("Total = " + total);
        System.out.println("Percentage = " + per);

        // Use switch statement to calculate grade
        // Typecasting percentage into integer and dividing by 10
        switch ((int) per / 10) {

            // If percentage is between 90 and 99
            case 9:
                System.out.println("Grade A");
                break;

            // If percentage is between 80 and 89
            case 8:
                System.out.println("Grade B");
                break;

            // If percentage is between 70 and 79
            case 7:
                System.out.println("Grade C");
                break;

            // If percentage is between 60 and 69
            case 6:
                System.out.println("Grade D");
                break;

            // If percentage is below 60
            default:
                System.out.println("Grade F");
        }


        // Q5: Accept age and gender from user
        // Calculate interest rate according to age and gender
        //
        // Below or equal to 60:
        // Male = 5%
        // Female = 5.5%
        //
        // Above 60:
        // Male = 9%
        // Female = 9.5%

        int age;

        // Accept age from user
        System.out.print("Q5. Enter your age: ");
        age = sc.nextInt();

        // Accept gender from user (M/F)
        char gender;

        System.out.print("Enter your Gender (M/F): ");
        gender = sc.next().charAt(0);

        // Check whether age is above 60
        if (age > 60) {

            // Check whether gender is Male
            if (gender == 'M') {
                System.out.println("Interest = 9%");
            }

            // If gender is Female
            else {
                System.out.println("Interest = 9.5%");
            }
        }

        // If age is 60 or below
        else {

            // Check whether gender is Male
            if (gender == 'M') {
                System.out.println("Interest = 5%");
            }

            // If gender is Female
            else {
                System.out.println("Interest = 5.5%");
            }
        }

        // Close Scanner object
        sc.close();

    }
}
