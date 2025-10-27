import java.util.Scanner;

public class SweetOrSavory {

    // Method that takes a user's preference and prints an opinion summary
    public static void analyzePreference(String choice) {
        // Use two String methods
        String lower = choice.toLowerCase();  // String method #1
        int length = choice.length();         // String method #2

        System.out.println("\nYou entered: " + choice + " (" + length + " characters)");

        // Conditional statements
        if (lower.equals("sweet")) {
            System.out.println("Sweet foods are often linked with comfort and celebration.");
            System.out.println("According to discussions on Quora, many people enjoy sweets "
                + "because sugar triggers happiness hormones like dopamine.");
        } else if (lower.equals("savory")) {
            System.out.println("Savory foods are favored for their variety and satisfaction.");
            System.out.println("Quora users note that savory flavors feel more 'meal-like' "
                + "and are preferred for regular eating over time.");
        } else {
            System.out.println("That’s an interesting choice! People often balance both sweet "
                + "and savory flavors depending on their mood or culture.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Do people prefer sweet or savory foods?");
        System.out.println("Let's ask a few people and find out!");

        // Iteration (loop)
        int sweetCount = 0, savoryCount = 0;
        for (int i = 1; i <= 3; i++) {
            System.out.print("\nPerson " + i + ", do you prefer Sweet or Savory? ");
            String response = sc.nextLine();
            analyzePreference(response); // Call the method with a parameter

            // Compound Boolean condition
            if (response.equalsIgnoreCase("sweet") || response.equalsIgnoreCase("dessert")) {
                sweetCount++;
            } else if (response.equalsIgnoreCase("savory") || response.equalsIgnoreCase("salty")) {
                savoryCount++;
            }
        }

        // Print results
        System.out.println("\n--- Results ---");
        if (sweetCount > savoryCount) {
            System.out.println("Sweet foods are more popular in this group!");
        } else if (savoryCount > sweetCount) {
            System.out.println("Savory foods are more popular in this group!");
        } else {
            System.out.println("It's a tie — people enjoy both sweet and savory flavors!");
        }

        System.out.println("\n(Research Source: Quora discussion on 'Do you prefer sweet or savory foods?')");
        sc.close();
    }
}
