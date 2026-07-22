package day13;

import java.util.Scanner;

// 227. Create Session fields such as topic, duration, room and trainer.
class TrainingSession {
    String topic;
    int duration; // in hours
    String trainer;
    String room;

    // 228. Write the complete constructor.
    public TrainingSession(String topic, int duration, String trainer, String room) {
        this.topic = topic;
        this.duration = duration > 0 ? duration : 1; // Basic validation for valid range
        this.trainer = trainer;
        this.room = room;
    }

    // 229. Write shorter constructors.
    // Constructor with only topic
    public TrainingSession(String topic) {
        // 230. Use this(...) as the first statement in shorter constructors.
        this(topic, 1, "TBD", "TBD");
    }

    // Constructor with topic and duration
    public TrainingSession(String topic, int duration) {
        // 230. Use this(...) as the first statement in shorter constructors.
        this(topic, duration, "TBD", "TBD");
    }

    // 232. Display the initialized session details.
    public void displaySessionDetails() {
        System.out.println("\nSESSION DETAILS");
        System.out.println("Topic: " + topic);
        System.out.println("Duration: " + duration + " hours");
        System.out.println("Trainer: " + trainer);
        System.out.println("Room: " + room);
    }
}

public class SessionPlannerSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Reading console inputs for the full parameter verification
        System.out.print("Topic: ");
        String inputTopic = scanner.nextLine().trim();

        System.out.print("Duration: ");
        int inputDuration = scanner.nextInt();
        scanner.nextLine(); // Clear scanner buffer

        System.out.print("Trainer: ");
        String inputTrainer = scanner.nextLine().trim();

        System.out.print("Room: ");
        String inputRoom = scanner.nextLine().trim();

        // 231. Create objects using all constructor versions.
        // Object 1: Complete Parameterized Constructor (matches sample input)
        TrainingSession session1 = new TrainingSession(inputTopic, inputDuration, inputTrainer, inputRoom);

        // Object 2: One-parameter constructor
        TrainingSession session2 = new TrainingSession("Basic Syntax");

        // Object 3: Two-parameter constructor
        TrainingSession session3 = new TrainingSession("Object Oriented Programming", 3);

        // 232. Display details matching the expected output layout exactly
        session1.displaySessionDetails();

        scanner.close();
    }
}