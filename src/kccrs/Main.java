package kccrs;

import kccrs.gui.MainGUI;
import kccrs.models.Complaint;
import kccrs.services.*;
import kccrs.utils.InputValidator;

import java.util.Scanner;

/**
 * Main Application Entry Point
 * Supports both Console Mode and GUI Mode
 */
public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static ComplaintRegistrationService regService;
    private static PrioritizationService priorityService;
    private static ProcessingQueueService queueService;
    private static UndoService undoService;

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║   Karachi City Complaint & Response System (KCCRS)       ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        System.out.println("Select Mode:");
        System.out.println("1. GUI Mode (Recommended)");
        System.out.println("2. Console Mode");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            launchGUI();
        } else {
            launchConsole();
        }
    }

    private static void launchGUI() {
        System.out.println("\nLaunching GUI...\n");
        javax.swing.SwingUtilities.invokeLater(() -> {
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
        });
    }

    private static void launchConsole() {
        initializeServices();
        boolean running = true;

        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    handleComplaintRegistration();
                    break;
                case "2":
                    handlePrioritization();
                    break;
                case "3":
                    handleProcessingQueue();
                    break;
                case "4":
                    handleReports();
                    break;
                case "5":
                    handleUndo();
                    break;
                case "0":
                    running = false;
                    System.out.println("\nThank you for using KCCRS!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }
        }
    }

    private static void initializeServices() {
        regService = new ComplaintRegistrationService();
        priorityService = new PrioritizationService();
        queueService = new ProcessingQueueService();
        undoService = new UndoService();
        System.out.println("\n✓ Services initialized successfully\n");
    }

    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(60));
        System.out.println("1. Complaint Registration (Hash Table + Linked List)");
        System.out.println("2. Complaint Prioritization (Min Heap)");
        System.out.println("3. Processing Queue (FIFO Queue)");
        System.out.println("4. Daily Reports (Sorting Algorithms)");
        System.out.println("5. Undo Operations (Stack)");
        System.out.println("0. Exit");
        System.out.println("=".repeat(60));
        System.out.print("Enter choice: ");
    }

    private static void handleComplaintRegistration() {
        System.out.println("\n--- MODULE 1: Complaint Registration ---");
        System.out.println("1. Add New Complaint");
        System.out.println("2. Search Complaint");
        System.out.println("3. Display All Complaints");
        System.out.println("4. Back");
        System.out.print("Choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                addComplaint();
                break;
            case "2":
                searchComplaint();
                break;
            case "3":
                regService.displayAll();
                break;
        }
    }

    private static void addComplaint() {
        System.out.print("\nCitizen Name: ");
        String name = scanner.nextLine();

        if (!InputValidator.isValidName(name)) {
            System.out.println("❌ Invalid name");
            return;
        }

        System.out.println("\nArea Options: KORANGI, SADDAR, CLIFTON, GULSHAN, MALIR");
        System.out.print("Area: ");
        Complaint.Area area = InputValidator.parseArea(scanner.nextLine());

        System.out.print("Type (WATER/GARBAGE/ELECTRICITY/GAS/TRAFFIC): ");
        Complaint.Type type = InputValidator.parseType(scanner.nextLine());

        System.out.print("Severity (LOW/MEDIUM/HIGH/CRITICAL): ");
        Complaint.Severity severity = InputValidator.parseSeverity(scanner.nextLine());

        if (area == null || type == null || severity == null) {
            System.out.println("❌ Invalid input");
            return;
        }

        Complaint complaint = new Complaint(name, area, type, severity);
        boolean added = regService.addComplaint(complaint);

        if (added) {
            undoService.recordAdd(complaint.getComplaintId());
            System.out.println("\n✓ Complaint added successfully!");
            System.out.println("Complaint ID: " + complaint.getComplaintId());
        } else {
            System.out.println("❌ Duplicate complaint detected");
        }
    }

    private static void searchComplaint() {
        System.out.print("\nEnter Complaint ID: ");
        String id = scanner.nextLine();

        Complaint complaint = regService.searchById(id);
        if (complaint != null) {
            System.out.println("\n" + complaint.getDetails());
        } else {
            System.out.println("❌ Complaint not found");
        }
    }

    private static void handlePrioritization() {
        System.out.println("\n--- MODULE 2: Complaint Prioritization ---");
        System.out.println("1. Add All to Priority Queue");
        System.out.println("2. Process Urgent Complaint");
        System.out.println("3. View Priority Queue");
        System.out.print("Choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                Complaint[] all = regService.getAllComplaints();
                for (Complaint c : all) {
                    priorityService.addToPriorityQueue(c);
                }
                System.out.println("✓ Added " + all.length + " complaints to priority queue");
                break;
            case "2":
                Complaint urgent = priorityService.processUrgent();
                if (urgent != null) {
                    System.out.println("✓ Processed: " + urgent.getComplaintId());
                } else {
                    System.out.println("Priority queue is empty");
                }
                break;
            case "3":
                priorityService.displayPriorityQueue();
                break;
        }
    }

    private static void handleProcessingQueue() {
        System.out.println("\n--- MODULE 3: Processing Queue ---");
        System.out.println("1. Add All to Queue");
        System.out.println("2. Process Next (FIFO)");
        System.out.println("3. View Queue");
        System.out.print("Choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                Complaint[] all = regService.getAllComplaints();
                for (Complaint c : all) {
                    queueService.enqueue(c.getComplaintId());
                }
                System.out.println("✓ Added " + all.length + " to queue");
                break;
            case "2":
                String id = queueService.dequeue();
                if (id != null) {
                    undoService.recordProcess(id);
                    System.out.println("✓ Processed: " + id);
                } else {
                    System.out.println("Queue is empty");
                }
                break;
            case "3":
                queueService.displayQueue();
                break;
        }
    }

    private static void handleReports() {
        System.out.println("\n--- MODULE 4: Daily Reports ---");
        System.out.println("1. Sort by Area (QuickSort)");
        System.out.println("2. Sort by Severity (MergeSort)");
        System.out.println("3. Sort by Time (InsertionSort)");
        System.out.println("4. Complete Report");
        System.out.print("Choice: ");

        String choice = scanner.nextLine();
        Complaint[] complaints = regService.getAllComplaints();

        switch (choice) {
            case "1":
                ReportService.generateReportByArea(complaints, "QUICK");
                break;
            case "2":
                ReportService.generateReportBySeverity(complaints, "MERGE");
                break;
            case "3":
                ReportService.generateReportByTime(complaints, "INSERTION");
                break;
            case "4":
                ReportService.generateCompleteReport(complaints);
                break;
        }
    }

    private static void handleUndo() {
        System.out.println("\n--- MODULE 5: Undo Operations ---");
        System.out.println("1. Undo Last Added");
        System.out.println("2. Undo Last Processed");
        System.out.println("3. View Added History");
        System.out.println("4. View Processed History (Reverse)");
        System.out.print("Choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                String id = undoService.undoLastAdded();
                if (id != null) {
                    regService.deleteComplaint(id);
                    System.out.println("✓ Undone: Removed " + id);
                } else {
                    System.out.println("No additions to undo");
                }
                break;
            case "2":
                String pid = undoService.undoLastProcessed();
                if (pid != null) {
                    System.out.println("✓ Undone: " + pid);
                } else {
                    System.out.println("No processed complaints to undo");
                }
                break;
            case "3":
                undoService.displayAddedHistory();
                break;
            case "4":
                undoService.displayProcessedHistoryReverse();
                break;
        }
    }
}
