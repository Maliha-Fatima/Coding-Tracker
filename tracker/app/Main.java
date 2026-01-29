package com.maliha.tracker.app;

import com.maliha.tracker.service.TrackerService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TrackerService tracker = new TrackerService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Problem");
            System.out.println("2. Mark Revised");
            System.out.println("3. View All");
            System.out.println("4. Filter by Topic");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Problem Name: ");
                        String name = sc.nextLine();
                        System.out.print("Topic: ");
                        String topic = sc.nextLine();
                        System.out.print("Difficulty: ");
                        String diff = sc.nextLine();
                        tracker.addProblem(name, topic, diff);
                        break;

                    case 2:
                        System.out.print("Problem Name: ");
                        name = sc.nextLine();
                        tracker.markRevised(name);
                        break;

                    case 3:
                        tracker.showAll();
                        break;

                    case 4:
                        System.out.print("Topic: ");
                        topic = sc.nextLine();
                        tracker.filterByTopic(topic);
                        break;

                    case 5:
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
