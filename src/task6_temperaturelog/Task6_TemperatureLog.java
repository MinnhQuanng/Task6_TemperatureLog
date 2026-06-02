package task6_temperaturelog;

import java.util.Scanner;

public class Task6_TemperatureLog {

    // Node class
    static class Node {

        double temperature;
        Node next;

        public Node(double temperature) {
            this.temperature = temperature;
            this.next = null;
        }
    }

    // Head of main list
    private Node head;

    // Head of second list
    private Node secondHead;

    /*
     * Insert a temperature into the main list
     * while maintaining ascending order.
     * Duplicate values are not allowed.
     */
    public void insertSorted(double temperature) {

        Node newNode = new Node(temperature);

        // Empty list
        if (head == null) {
            head = newNode;
            System.out.println("Inserted: " + temperature);
            return;
        }

        // Duplicate at head
        if (head.temperature == temperature) {
            System.out.println("Duplicate temperature rejected.");
            return;
        }

        // Insert before head
        if (temperature < head.temperature) {
            newNode.next = head;
            head = newNode;
            System.out.println("Inserted: " + temperature);
            return;
        }

        Node current = head;

        while (current.next != null
                && current.next.temperature < temperature) {
            current = current.next;
        }

        // Duplicate check
        if (current.next != null
                && current.next.temperature == temperature) {
            System.out.println("Duplicate temperature rejected.");
            return;
        }

        newNode.next = current.next;
        current.next = newNode;

        System.out.println("Inserted: " + temperature);
    }

    /*
     * Search a temperature in the list.
     * Print index if found.
     */
    public boolean search(double temperature) {

        Node current = head;
        int index = 0;

        while (current != null) {

            if (current.temperature == temperature) {
                System.out.println(
                        temperature + " found at index " + index);
                return true;
            }

            current = current.next;
            index++;
        }

        System.out.println(temperature + " not found.");
        return false;
    }

    /*
     * Bonus:
     * Recursive search wrapper method.
     */
    public boolean searchRecursive(double temperature) {
        return searchRecursive(head, temperature, 0);
    }

    /*
     * Recursive search helper.
     */
    private boolean searchRecursive(
            Node node,
            double temperature,
            int index) {

        if (node == null) {
            System.out.println(temperature + " not found.");
            return false;
        }

        if (node.temperature == temperature) {
            System.out.println(
                    temperature + " found at index " + index);
            return true;
        }

        return searchRecursive(
                node.next,
                temperature,
                index + 1);
    }

    /*
     * Insert into second sorted list.
     */
    private void insertSecondSorted(double temperature) {

        Node newNode = new Node(temperature);

        if (secondHead == null) {
            secondHead = newNode;
            return;
        }

        if (temperature < secondHead.temperature) {
            newNode.next = secondHead;
            secondHead = newNode;
            return;
        }

        Node current = secondHead;

        while (current.next != null
                && current.next.temperature < temperature) {
            current = current.next;
        }

        if (current.next != null
                && current.next.temperature == temperature) {
            return;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    /*
     * Build second list from user input.
     */
    public void buildSecondList(String data) {

        secondHead = null;

        String[] values = data.split(",");

        for (String value : values) {

            double temp = Double.parseDouble(value.trim());

            insertSecondSorted(temp);
        }

        System.out.println("Second list created.");
    }

    /*
     * Merge second sorted list into main list.
     * Reuse nodes from second list.
     * Time Complexity: O(n + m)
     */
    public void mergeSorted(Node otherHead) {

        if (otherHead == null) {
            System.out.println("Second list is empty.");
            return;
        }

        Node dummy = new Node(0);

        Node tail = dummy;

        Node p1 = head;
        Node p2 = otherHead;

        while (p1 != null && p2 != null) {

            if (p1.temperature < p2.temperature) {

                tail.next = p1;
                p1 = p1.next;

            } else if (p1.temperature > p2.temperature) {

                tail.next = p2;
                p2 = p2.next;

            } else {

                // Keep one copy only
                tail.next = p1;

                p1 = p1.next;
                p2 = p2.next;
            }

            tail = tail.next;
        }

        if (p1 != null) {
            tail.next = p1;
        }

        if (p2 != null) {
            tail.next = p2;
        }

        head = dummy.next;

        System.out.println("Lists merged successfully.");
    }

    /*
     * Print the main list.
     */
    public void printList() {

        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = head;

        System.out.print("Temperature List: ");

        while (current != null) {

            System.out.print(current.temperature);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }

    /*
     * Main program.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Task6_TemperatureLog log = new Task6_TemperatureLog();

        int choice;

        do {
            System.out.println("\n===== TEMPERATURE LOG MENU =====");
            System.out.println("1. Insert Temperature");
            System.out.println("2. Search Temperature");
            System.out.println("3. Recursive Search");
            System.out.println("4. Build Second List");
            System.out.println("5. Merge Lists");
            System.out.println("6. Print Main List");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter temperature: ");
                    double tempInsert
                            = Double.parseDouble(sc.nextLine());

                    log.insertSorted(tempInsert);
                    break;

                case 2:
                    System.out.print("Enter temperature to search: ");
                    double tempSearch
                            = Double.parseDouble(sc.nextLine());

                    log.search(tempSearch);
                    break;

                case 3:
                    try {
                        System.out.print("Enter temperature to search: ");
                        double tempRecursive = Double.parseDouble(sc.nextLine());

                        log.searchRecursive(tempRecursive);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Please enter a valid number.");
                    }
                    break;

                case 4:
                    System.out.println(
                            "Enter temperatures separated by commas:");
                    System.out.print("Example: 10.0, 14.5, 20.0\n");

                    String input = sc.nextLine();

                    log.buildSecondList(input);
                    break;

                case 5:
                    log.mergeSorted(log.secondHead);
                    break;

                case 6:
                    log.printList();
                    break;

                case 7:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
