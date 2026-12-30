import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Feedback {
    int id;
    String name;
    String message;
    int rating;

    Feedback(int id, String name, String message, int rating) {
        this.id = id;
        this.name = name;
        this.message = message;
        this.rating = rating;
    }

    void display() {
        System.out.println("\nFeedback ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Message: " + message);
        System.out.println("Rating: " + rating + "/5");
    }
}

public class FeedbackManagementSystem {

    static ArrayList<Feedback> feedbackList = new ArrayList<>();
    static Queue<Feedback> feedbackQueue = new LinkedList<>();
    static Scanner sc = new Scanner(System.in);
    static int id = 1;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== FEEDBACK MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Feedback");
            System.out.println("2. View All Feedback");
            System.out.println("3. Search Feedback");
            System.out.println("4. Process Feedback");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addFeedback();
                    break;
                case 2:
                    viewFeedback();
                    break;
                case 3:
                    searchFeedback();
                    break;
                case 4:
                    processFeedback();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    static void addFeedback() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Feedback: ");
        String message = sc.nextLine();

        System.out.print("Enter Rating (1-5): ");
        int rating = sc.nextInt();
        sc.nextLine();

        if (rating < 1 || rating > 5) {
            System.out.println("Invalid rating!");
            return;
        }

        Feedback f = new Feedback(id++, name, message, rating);
        feedbackList.add(f);
        feedbackQueue.add(f);

        System.out.println("Feedback Added Successfully!");
    }

    static void viewFeedback() {
        if (feedbackList.isEmpty()) {
            System.out.println("No feedback available.");
            return;
        }

        for (Feedback f : feedbackList) {
            f.display();
        }
    }

    static void searchFeedback() {
        System.out.print("Enter Feedback ID: ");
        int searchId = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Feedback f : feedbackList) {
            if (f.id == searchId) {
                f.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Feedback Not Found!");
        }
    }

    static void processFeedback() {
        if (feedbackQueue.isEmpty()) {
            System.out.println("No pending feedback.");
            return;
        }

        Feedback f = feedbackQueue.poll();
        System.out.println("Processing Feedback:");
        f.display();
        System.out.println("Feedback Processed Successfully!");
    }
}
