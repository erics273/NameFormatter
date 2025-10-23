package com.pluralsight;

public class TheApp {
    public static void main(String[] args) {
        System.out.println("This is where I will test my code");

        System.out.println(NameFormatter.format("Mel", "Johnson")); // Johnson, Mel
        System.out.println(NameFormatter.format("Dr.", "Mel", "B", "Johnson", "PhD")); // Johnson, Dr. Mel B, PhD
        System.out.println(NameFormatter.format("Mel B Johnson, PhD")); // Johnson, Mel B, PhD
    }
}
