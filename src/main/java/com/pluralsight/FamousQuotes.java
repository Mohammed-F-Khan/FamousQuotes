package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {
        // an array of 10 quotes
        String[] quotes = {
                "The only way to do great work is to love what you do. - Steve Jobs",
                "Innovation distinguishes between a leader and a follower. - Steve Jobs",
                "Life is what happens when you're busy making other plans. - John Lennon",
                "The future belongs to those who believe in the beauty of their dreams. - Eleanor Roosevelt",
                "It is during our darkest moments that we must focus to see the light. - Aristotle",
                "The only impossible journey is the one you never begin. - Tony Robbins",
                "In the end, we will remember not the words of our enemies, but the silence of our friends. - Martin Luther King Jr.",
                "The best time to plant a tree was 20 years ago. The second best time is now. - Chinese Proverb",
                "Your time is limited, don't waste it living someone else's life. - Steve Jobs",
                "Be yourself; everyone else is already taken. - Oscar Wilde"
        };

        // A scanner to read user input
        Scanner scanner = new Scanner(System.in);
        String continueChoice;

        // loop to let user see multiple quotes
        do{
            System.out.println("\nSelect a number between 1-10 to see a quote, or enter 0 for a random quote:");

            // Exception handling with try/catch
            try{
                int choice = scanner.nextInt();

                if (choice == 0) {
                    int randomIndex = (int)(Math.random() * quotes.length);
                    System.out.println("\nrandom Quote:");
                    System.out.println(quotes[randomIndex]);
                } else {
                  // display the selected quote and subtract 1 because arrays start at index 0
                  System.out.println("\nQuote #" + choice +":");
                  System.out.println(quotes[choice - 1]);
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                // this cathes when user enters a number outside 1-10
                System.out.println("Error; Please select a number between 1 and 10.");
            } catch (Exception e) {
                // this catches any other errors like a text
                System.out.println("error: Invalid input. Please enter a nubmer.");
                scanner.nextLine(); // Clear the invalid input
            }

            // Ask if user wants to tcontinue
            System.out.print("\nDo you wnat to see another quote? (yes/no): ");
            continueChoice = scanner.next();
        } while (continueChoice.equalsIgnoreCase("yes"));

        System.out.println("\nThank you for using Famous Quotes!");
        scanner.close();
    }
}