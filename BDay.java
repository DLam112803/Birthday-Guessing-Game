/*
Header Info:
Name: David Lam
Date: 8/30/2024
Assignment: Birthday Guessing Game
Course Section: CSC-1120-01
Brief Desc.: The user will be prompted with 5 cards to see if their day of birth is in them. At the end the
program will show the user's date of birth.
 */
import java.util.Scanner;

public class BDay {
    public static void main (String args[])
    {
        //Below  are the variables for the program
        Scanner scan = new Scanner(System.in);
        int bday = 0;
        int response;

        /*Represent the cards and their days.
        Additionally, prompts if their day is in the card or not,
        adding to the final bday to show the user's day of birth.
        */
        System.out.println("Card 0\n" + "1 3 5 7\n" + "9 11 13 15\n" + "17 19 21 23\n" + "25 27 29 31\n");
        System.out.println("Is your day of birth in Card 0? (Enter 0 for No & 1 for Yes)");
        response = scan.nextInt();
        /* If the response is 1 (yes) then an amount will be added to bday according to the card
        which will allow the bday to represent the user's day of birth at the end.
         */
        if (response == 1)
        {
            bday += 1;
        }

        System.out.println("Card 1\n" + "2 3 6 7\n" + "10 11 14 15\n" + "18 19 22 23\n" + "26 27 30 31\n");
        System.out.println("Is your day of birth in Card 1? (Enter 0 for No & 1 for Yes)");
        response = scan.nextInt();
        if (response == 1)
        {
            bday += 2;
        }

        System.out.println("Card 2\n" + "4 5 6 7\n" + "12 13 14 15\n" + "20 21 22 23\n" + "28 29 30 31\n");
        System.out.println("Is your day of birth in Card 2? (Enter 0 for No & 1 for Yes)");
        response = scan.nextInt();
        if (response == 1)
        {
            bday += 4;
        }

        System.out.println("Card 3\n" + "8 9 10 11\n" + "12 13 14 15\n" + "24 25 26 27\n" + "28 29 30 31\n");
        System.out.println("Is your day of birth in Card 3? (Enter 0 for No & 1 for Yes)");
        response = scan.nextInt();
        if (response == 1)
        {
            bday += 8;
        }


        System.out.println("Card 4\n" + "16 17 18 19\n" + "20 21 22 23\n" + "24 25 26 27\n" + "28 29 30 31\n");
        System.out.println("Is your day of birth in Card 4? (Enter 0 for No & 1 for Yes)");
        response = scan.nextInt();
        if (response == 1)
        {
            bday += 16;
        }


        System.out.println("Your birthday is " + bday + "!");
    }

    // logic for assigning values based on user input
}
