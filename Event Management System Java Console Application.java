package eventmanagementsystem;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class EventManagementSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("\n === EVENT MANAGEMENT SYSTEM ===");

        String[] event = { "Software Conference", "Main Auditorium", "2:00 PM" };

        Set<String> workshops = new HashSet<>();
        workshops.add("python");
        workshops.add("java");
        workshops.add("mern");

        Map<String, Map<String, String>> attendees = new HashMap<>();

        while (true) {

            System.out.println("\n === MAIN MENU ===");
            System.out.println("1. View event information");
            System.out.println("2. Register attendee");
            System.out.println("3. Enroll in a workshop");
            System.out.println("4. View all attendees");
            System.out.println("5. Exit");
            System.out.println("\n Enter the desired option:");

            String option = input.nextLine();

            switch (option) {

                case "1":
                    System.out.println("\n === EVENT INFORMATION ===");
                    System.out.println(
                        "Event name: " + event[0] +
                        " - Location: " + event[1] +
                        " - Time: " + event[2]
                    );
                    break;

                case "2":
                    System.out.println("\n Attendee document ID: ");
                    String document = input.nextLine().trim();

                    if (attendees.containsKey(document)) {
                        System.out.println("This document is already registered!");
                    } else {

                        Map<String, String> attendeeData = new HashMap<>();

                        System.out.println("Attendee last name: ");
                        String lastName = input.nextLine().trim().toUpperCase();

                        System.out.println("Attendee first name: ");
                        String firstName = input.nextLine().trim().toUpperCase();

                        System.out.println("Attendee city: ");
                        String city = input.nextLine().trim().toUpperCase();

                        attendeeData.put("Last Name", lastName);
                        attendeeData.put("First Name", firstName);
                        attendeeData.put("City", city);
                        attendeeData.put("Workshop", "None");

                        attendees.put(document, attendeeData);

                        System.out.println("\n Attendee registered successfully");
                    }
                    break;

                case "3":
                    if (attendees.isEmpty()) {
                        System.out.println("\n There are no registered attendees");
                    } else {

                        System.out.println("Available workshops: " + workshops);

                        System.out.println("\n Attendee document ID: ");
                        String workshopDoc = input.nextLine().trim();

                        if (attendees.containsKey(workshopDoc)) {

                            System.out.println("Enter the desired workshop: ");
                            String workshop = input.nextLine().trim().toLowerCase();

                            if (workshops.contains(workshop)) {
                                attendees.get(workshopDoc)
                                         .put("Workshop", workshop.toUpperCase());
                                System.out.println("Workshop assigned successfully");
                            } else {
                                System.out.println("This workshop does not exist");
                            }

                        } else {
                            System.out.println("Document not found");
                        }
                    }
                    break;

                case "4":
                    if (attendees.isEmpty()) {
                        System.out.println("\n There are no registered attendees");
                    } else {

                        System.out.println("\n === ATTENDEE LIST ===");

                        for (String doc : attendees.keySet()) {

                            System.out.println("\n Document: " + doc);

                            Map<String, String> data = attendees.get(doc);
                            for (String key : data.keySet()) {
                                System.out.println(" " + key + " : " + data.get(key));
                            }
                        }
                    }
                    break;

                case "5":
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option!");
                    break;
            }

            if (option.equals("5")) {
                break;
            }
        }
    }
}
