import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperatures {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize days of the week
        ArrayList<String> daysOfWeek = new ArrayList<>();
        daysOfWeek.add("Monday");
        daysOfWeek.add("Tuesday");
        daysOfWeek.add("Wednesday");
        daysOfWeek.add("Thursday");
        daysOfWeek.add("Friday");
        daysOfWeek.add("Saturday");
        daysOfWeek.add("Sunday");

        // Initialize temperature list
        ArrayList<Double> temperatures = new ArrayList<>();

        // Prompt user to enter temperatures for each day
        for (String day : daysOfWeek) {
            System.out.print("Enter the average temperature for " + day + ": ");
            double temp = input.nextDouble();
            temperatures.add(temp);
        }

        input.nextLine(); // Clear newline character left by nextDouble()

        // Ask user for a specific day or "week"
        System.out.print("\nEnter a day of the week to view its temperature, or type 'week' to see all temperatures and the weekly average: ");
        String userInput = input.nextLine().trim().toLowerCase();

        if (userInput.equals("week")) {
            double total = 0;

            System.out.println("\nTemperatures for the week:");
            for (int i = 0; i < daysOfWeek.size(); i++) {
                System.out.println(daysOfWeek.get(i) + ": " + temperatures.get(i) + " degrees");
                total += temperatures.get(i);
            }

            double average = total / temperatures.size();
            System.out.printf("Weekly Average Temperature: %.2f degrees\n", average);

        } else {
            // Capitalize first letter to match day format
            String formattedInput = userInput.substring(0, 1).toUpperCase() + userInput.substring(1);

            if (daysOfWeek.contains(formattedInput)) {
                int index = daysOfWeek.indexOf(formattedInput);
                System.out.println(formattedInput + "'s temperature: " + temperatures.get(index) + " degrees");
            } else {
                System.out.println("Invalid input. Please enter a valid day or 'week'.");
            }
        }

        input.close();
    }
}
