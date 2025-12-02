// ============================================================================
// Advent-of-Code-2025: Day 01 Solution
// Author: Eccyolk
// Date: 01/12/2025
//
// Description: 
// This Java program solves the Day 01 challenge of Advent of Code 2025.
// It reads a list of dial rotations from an input file and calculates
// how many times the dial lands on 0, both during and at the end of rotations.
// ============================================================================

package day01;

// Import Java utilities
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        try {
            // Create objects to read data from file
            File file = new File("day01/input.txt");
            Scanner scanner = new Scanner(file);
            List<String> rotations = new ArrayList<>();

            // Initialise variables
            int dialPosition = 50;
            int zeroCount = 0;

            // Store all rotations in a list
            while (scanner.hasNextLine())
                rotations.add(scanner.nextLine());

            // Process each rotation
            for (String rotation : rotations) {
                char direction = rotation.charAt(0);
                int distance = Integer.parseInt(rotation.substring(1));

                // Determine step (+1 for R, -1 for L)
                int step = direction == 'R' ? 1 : -1;

                // Move dial one click at a time and count zeros
                for (int i = 0; i < distance; i++) {
                    dialPosition += step;

                    // Wrap dial around 0-99
                    if (dialPosition == 100) {
                        dialPosition = 0;
                    } else if (dialPosition == -1) {
                        dialPosition = 99;
                    }

                    // Count when dial lands on 0
                    if (dialPosition == 0) {
                        zeroCount++;
                    }
                }
            }

            // Close the scanner
            scanner.close();

            // Output password
            System.out.println("The password is: " + zeroCount);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}