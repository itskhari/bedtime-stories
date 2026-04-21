package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;
import java.io.*;

public class BedTimeApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Pick a story to read");
        System.out.println("1. Goldilocks");
        System.out.println("2. Hansel and Gretel");
        System.out.println("3. Mary Had a Little Lamb");
        System.out.print("Enter choice here: ");
        int choice = sc.nextInt();
        sc.nextLine();

        String poem = "";

        if (choice == 1) {
            poem = "src/main/resources/goldilocks.txt";
        } else if (choice == 2) {
            poem = "src/main/resources/hansel_and_gretel.txt";
        } else if (choice == 3) {
            poem = "src/main/resources/mary_had_a_little_lamb.txt";
        } else {
            System.out.println("Invalid Choice");
        }

        try {

            FileReader fileReader = new FileReader((poem));
            BufferedReader bufReader = new BufferedReader(fileReader);

            String line;
            int numbLine = 1;

            while((line = bufReader.readLine()) != null) {
                System.out.println(numbLine + ". " + line);
                numbLine++;
            }

            bufReader.close();
        }
        catch(Exception e) {
            System.out.println("Could not read file");
        }
    }
}
