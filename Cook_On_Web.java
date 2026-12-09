
package my;

import java.util.Scanner;

public class Cook_On_Web {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int User_Selection,Food_Selection,quantity;
        double totalBill = 0;
        

        do {

            System.out.println("\n--------------------------------");
            System.out.println("      Welcome To Sam Delight");
            System.out.println("--------------------------------");

            System.out.println("\nMenu");
            System.out.println("|1. Starters    |");
            System.out.println("|2. Main Course |");
            System.out.println("|3. Desserts    |");
            System.out.println("|4. Quit        |");

            System.out.print("\nSelect Your Cuisine: ");
            User_Selection = sc.nextInt();

            switch (User_Selection) {

            // STARTERS
            case 1:

                System.out.println("\n-------- STARTERS MENU --------");
                System.out.println("|1. Veg Manchurian   - Rs.120|");
                System.out.println("|2. Paneer Tikka     - Rs.180|");
                System.out.println("|3. French Fries     - Rs.100|");
               

                System.out.print("\nSelect Food Item: ");
                Food_Selection = sc.nextInt();

                System.out.print("Enter Quantity: ");
                quantity = sc.nextInt();

                switch (Food_Selection) {
                case 1:
                    totalBill += 120 * quantity;
                    System.out.println("Veg Manchurian Added!");
                    break;
                case 2:
                    totalBill += 180 * quantity;
                    System.out.println("Paneer Tikka Added!");
                    break;
                case 3:
                    totalBill += 100 * quantity;
                    System.out.println("French Fries Added!");
                    break;
              
                default:
                    System.out.println("Invalid Food Selection!");
                }

                break;

            // MAIN COURSE
            case 2:

                System.out.println("\n-------- MAIN COURSE MENU --------");
                System.out.println("|1. Veg Biryani            - Rs.180|");
                System.out.println("|2. Paneer Butter Masala   - Rs.220|");
                System.out.println("|3. Dal Tadka              - Rs.150|");
                											  
                System.out.print("\nSelect Food Item: ");
                Food_Selection = sc.nextInt();

                System.out.print("Enter Quantity: ");
                quantity = sc.nextInt();

                switch (Food_Selection) {
                case 1:
                    totalBill += 180 * quantity;
                    System.out.println("Veg Biryani Added!");
                    break;
                case 2:
                    totalBill += 220 * quantity;
                    System.out.println("Paneer Butter Masala Added!");
                    break;
                case 3:
                    totalBill += 150 * quantity;
                    System.out.println("Dal Tadka Added!");
                    break;
               
                default:
                    System.out.println("Invalid Food Selection!");
                }

                break;

            // DESSERTS
            case 3:

                System.out.println("\n-------- DESSERTS MENU --------");
                System.out.println("|1. Ice Cream        - Rs.80 |");
                System.out.println("|2. Gulab Jamun      - Rs.60 |");
                System.out.println("|3. Chocolate Cake   - Rs.120|");
                

                System.out.print("\nSelect Food Item: ");
                Food_Selection = sc.nextInt();

                System.out.print("Enter Quantity: ");
                quantity = sc.nextInt();

                switch (Food_Selection) {
                case 1:
                    totalBill += 80 * quantity;
                    System.out.println("Ice Cream Added!");
                    break;
                case 2:
                    totalBill += 60 * quantity;
                    System.out.println("Gulab Jamun Added!");
                    break;
                case 3:
                    totalBill += 120 * quantity;
                    System.out.println("Chocolate Cake Added!");
                    break;
               
                default:
                    System.out.println("Invalid Food Selection!");
                }

                break;

            // QUIT
            case 4:
            	double Gst= totalBill*9/100;
                double GrandTotal= Gst + totalBill;

                System.out.println("\n--------------------------------");
                System.out.println("          THANK YOU!");
                System.out.println("    Visit Sam Delight Again");
                System.out.println("--------------------------------");

                System.out.println("Your Total Bill = Rs." + totalBill);
                System.out.println("Gst             = Rs."+Gst);
                System.out.println("--------------------------------");
                System.out.println("Grand Total     = Rs."+GrandTotal);
                System.out.println("--------------------------------");
                

                break;

            default:
                System.out.println("Aareee bhai/behen Menu me se kuch Select Kar lee!");
            }

        } while (User_Selection != 4);
    }
}
