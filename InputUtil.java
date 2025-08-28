package com.bookingapp.util;
import java.time.LocalDate;
	import java.time.format.DateTimeFormatter;
	import java.util.Scanner;

	public class InputUtil {
	    private static final Scanner sc = new Scanner(System.in);
	    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("dd-MM-yyyy");

	    public static int readInt(String prompt) {
	        while (true) {
	            System.out.print(prompt);
	            try {
	                String line = sc.nextLine().trim();
	                return Integer.parseInt(line);
	            } catch (Exception e) {
	                System.out.println("[ERR] Enter a valid integer.");
	            }
	        }
	    }

	    public static double readDouble(String prompt) {
	        while (true) {
	            System.out.print(prompt);
	            try {
	                String line = sc.nextLine().trim();
	                return Double.parseDouble(line);
	            } catch (Exception e) {
	                System.out.println("[ERR] Enter a valid number.");
	            }
	        }
	    }

	    public static String readLine(String prompt) {
	        System.out.print(prompt);
	        return sc.nextLine().trim();
	    }

	    public static java.time.LocalDate readDate(String prompt) {
	        while (true) {
	            System.out.print(prompt + " (dd-MM-yyyy): ");
	            try {
	                String line = sc.nextLine().trim();
	                return LocalDate.parse(line, DF);
	            } catch (Exception e) {
	                System.out.println("[ERR] Invalid date format.");
	            }
	        }
	    }
	}

