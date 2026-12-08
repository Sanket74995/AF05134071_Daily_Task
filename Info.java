package my;
import java.util.Scanner;

public class Info {
	public static void main(String args[]) {
//		Demo Program for Scanner function
		Scanner sc = new Scanner(System.in);
		System.out.println("Type You Info:");
		String name = sc.nextLine();
		System.out.println("-----------------------");
		System.out.println("Your Info :"+name);
		
		
		//Q1 write a program to except a number from user if number is even find out the square
		int num=6;
		if(num%2==0) {
			int square=num*num;
			System.out.println("Q1. Square"+square);
		}
		
		
		//Q2 WRT accept num from user if num is +then find out the cube if negative square
		 int n;
		 System.out.println("Q2. Enter number");
	        n = sc.nextInt();

	        if (n > 0) {
	            System.out.println("Cube = " + (n * n * n));
	        }
	        else {
	            System.out.println("Square = " + (n * n));
	        }
	        
	        
	        //Q3 WRT accept marks of 5 subject and find out grade and display output
	        int num1;
	        System.out.print(" Q3. Enter a number: ");
	        num1 = sc.nextInt();

	        if (num1 > 0) {
	            System.out.println("Positive");
	        }
	        else if (num1 < 0) {
	            System.out.println("Negative");
	        }
	        else {
	            System.out.println("Neutral");
	        }
	        
	        
	        //Q4 WRT accept marks of 5 subject and find out grade and display output
	        int a, b, c, d, e, total;
	        double per;

	        System.out.println("Enter marks of 5 subjects:");
	        a = sc.nextInt();
	        b = sc.nextInt();
	        c = sc.nextInt();
	        d = sc.nextInt();
	        e = sc.nextInt();

	        total = a + b + c + d + e;
	        per = total / 5.0;

	        System.out.println("Total = " + total);
	        System.out.println("Percentage = " + per);

	        switch ((int) per / 10) {
	          
	            case 9:
	                System.out.println("Grade A");
	                break;

	            case 8:
	                System.out.println("Grade B");
	                break;

	            case 7:
	                System.out.println("Grade C");
	                break;

	            case 6:
	                System.out.println("Grade D");
	                break;

	            default:
	                System.out.println("Grade F");
	        }
	        
	       //Q5 WRt to accept age and gender from userr display acc to condition  1.age is blow 60 intrest male=5% female=5.5 above 60 male 9 and female=9.5
	       
	        int age;
	        System.out.print(" Q5 . Enter your age:");
	        age = sc.nextInt();
	        
	        char gender;
	        System.out.print(" Enter your Gemder M/F:");
	        gender = sc.next().charAt(0);
	        
	        if(age>60) {
	        	if(gender=='M') {
	        		System.out.println("Intrest = 9%");
	        	}
	        	else {
	        		System.out.println("Intrest = 9.5%");
	        	}
	        }
	        else {
	            if (gender == 'M')
	                System.out.println("Interest = 5%");
	            else
	                System.out.println("Interest = 5.5%");
	        }
	        
			
		}
		
		

	}

