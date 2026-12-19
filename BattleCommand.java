import java.util.Scanner;
import java.util.InputMismatchException;
public class BattleCommand
{
    public static void main(String[] args)
    {
        //displays menu, creates scanner, makes list, and starts command loop
        displayMenu();
        Scanner sc = new Scanner(System.in);
        WarforgedList w = new WarforgedList();
        while (true) {
            System.out.print("Enter Command: ");
            int command = safeInputInt(sc);
            if (command == 1) {
                w.addWarforged(createWarforged(sc));
            } else if (command == 2) {
                System.out.print("(Note: make a new Warforged before inserting it) ");
                Warforged newBot = createWarforged(sc);
                int inserted = takeIdInput(sc);
                if (w.insertAfter(inserted, newBot)) {
                    System.out.println("Warforged successfully inserted.");
                }
            } else if (command == 3) {
                w.removeFirst();
            } else if (command == 4) {
                int removed = takeIdInput(sc);
                if (w.removeById(removed)) {
                    System.out.println("Warforged successfully removed.");
                }
            } else if (command == 5) {
                w.display();
            } else if (command == 6) {
                int searchId = takeIdInput(sc);
                Warforged found = w.findById(searchId);
                if (found == null) {
                    System.out.println("Unable to find Warforged of that ID.");
                } else {
                    System.out.println(found);
                }
            } else if (command == 7) {
                int recipiantId = takeIdInput(sc);
                System.out.print("How much health are you repairing: ");
                int repairAmount = safeInputInt(sc);
                Warforged recipiant = w.findById(recipiantId);
                if (recipiant == null) {
                    System.out.println("Unable to find Warforged of that ID.");
                } else {
                    System.out.println(recipiant.getName() + " repaired.");
                    System.out.println("Previous Health: " + recipiant.getHealth());
                    recipiant.getRepairs(repairAmount);
                    System.out.println("Current Health: " + recipiant.getHealth());
                }
            } else if (command == 8) {
                System.out.print("How strong is the oncoming attack: ");
                int enemyPower = safeInputInt(sc);
                w.enemyAttack(enemyPower);
            } else if (command == 9) {
                w.showStats();
            } else if (command == 10) {
                if (w.validateStructure()) {
                    System.out.println("All systems are stable.");
                } else {
                    System.out.println("Something is wrong.");
                }
            } else if (command == 0) {
                System.out.println("Goodbye.");
                break;
            } else {
                System.out.println("Error: Command not found. Please try again.");
            }
            System.out.println();
        }
    }
    public static Warforged createWarforged(Scanner input) { //makes a Warforged based on user input
        System.out.println("What is the Warforged's ID?");
        int botID = safeInputInt(input);
        System.out.println("What is the Warforged's name?");
        String botName = input.nextLine();
        System.out.println("What is the Warforged's health?");
        int botHealth = safeInputInt(input);
        System.out.println("What is the Warforged's attack power?");
        int botPower = safeInputInt(input);
        return (new Warforged(botID, botName, botHealth, botPower));
    }
    public static void displayMenu() { //prints out the command menu
        System.out.println("========================================");
        System.out.println("||     Warforged Command Terminal     ||");
        System.out.println("========================================");
        System.out.println("1. Deploy Warforged\n2. Insert Reinforcement\n3. Remove Frontline Warforged");
        System.out.println("4. Remove Warforged by ID\n5. Display Squad\n6. Search for Warforged");
        System.out.println("7. Repair Warforged\n8. Execute Enemy Attack\n9. Display Squad Statistics");
        System.out.println("10. Run System Diagnostics\n0. Exit");
    }
    public static int takeIdInput(Scanner input) { //returns an inputted id
        System.out.print("What Warforged are you looking for (type ID): ");
        return safeInputInt(input);
    }
    public static int safeInputInt(Scanner input) { //takes an inputted integer without erroring at non-ints
        while(true) {
            try {
                int userInput = input.nextInt();
                input.nextLine();
                return userInput;
            } catch (InputMismatchException e) { //catch if input is not an int and continues the loop
                System.out.print("Please input an integer: ");
                input.nextLine();
            }
        }
    }
}
