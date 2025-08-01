package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numberList = new ArrayList<>();
        String regex = "-?\\d+"; 

        System.out.println("Enter numbers (type 'done' to finish):");

        while (true) {
            String input = scanner.next();
            if (input.equalsIgnoreCase("done")) break;

            if (input.matches(regex)) {
                numberList.add(Integer.parseInt(input));
            } else {
                System.out.println("Invalid input. Please enter a valid integer or 'done'.");
            }
        }

        if (numberList.isEmpty()) {
            System.out.println("No numbers entered.");
            return;
        }
        
        int[] numbers = numberList.stream().mapToInt(Integer::intValue).toArray();

        analyzeNumbers(numbers);


        ArrayList<Integer> ascending = new ArrayList<>(numberList);
        Collections.sort(ascending);

        ArrayList<Integer> descending = new ArrayList<>(numberList);
        Collections.sort(descending, Collections.reverseOrder());

        // Output
        System.out.println("Ascending order: " + ascending);
        System.out.println("Descending order: " + descending);
    }
    public static void analyzeNumbers(int... nums) {
        int even = 0, odd = 0, divBy3 = 0;

        for (int num : nums) {
            if (num % 2 == 0) even++;
            else odd++;

            if (num % 3 == 0) divBy3++;
        }

        System.out.println("\n=== Analysis ===");
        System.out.println("Total numbers: " + nums.length);
        System.out.println("Even numbers: " + even);
        System.out.println("Odd numbers: " + odd);
        System.out.println("Divisible by 3: " + divBy3);
    }
}