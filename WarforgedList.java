public class WarforgedList {
    private Node head;
    private Node dummyHead;
    public WarforgedList() {
        dummyHead = new Node(new Warforged());
        head = dummyHead;
        }
    public void addWarforged(Warforged robot) { //adds a Warforged at the front of the line
        if (checkValidID(robot.getID())) {
            Node newNode = new Node(robot);
            newNode.setNext(head.getNext());
            head.setNext(newNode);
            System.out.println("Warforged successfully added.");
        } else {
            System.out.println("Error: ID already in use.");
        }
    }
    public boolean insertAfter(int targetID, Warforged robot) { //adds a Warforged after a given id
        if (checkValidID(robot.getID())) {
            Node current = head.getNext();
            while (current != null) { //checks if each Warforged has the target ID
                if (current.getData().getID() == targetID) { 
                    Node newNode = new Node(robot);
                    newNode.setNext(current.getNext());
                    current.setNext(newNode);
                    return true;
                }
                current = current.getNext();
            } //returns false if the inserted id is invalid or the id was not in the list
            System.out.println("ID not found.");
            return false;
        } else {
            System.out.println("Error: ID already in use.");
            return false;
        }
    }
    public void removeFirst() { //removes the first Warforged from the list
        if (head.getNext() == null) {
            System.out.println("There are currently no Warforged.");
        } else {
            head.setNext(head.getNext().getNext());
            System.out.println("Warforged successfully removed");
        }
    }
    public boolean removeById(int id) { //removes a Warforged of a given id
        if (head.getNext() == null) {
            System.out.println("There are currently no Warforged.");
            return false;
        } else {
            Node current = head.getNext();
            Node prev = head;
            while (current != null) { //checks if each Warforged has the target ID
                if (current.getData().getID() == id) {
                    removeAfter(prev);
                    return true;
                }
                prev = current;
                current = current.getNext();
            } //returns false if the given id was not in the list or the list is empty
            System.out.println("ID not found.");
            return false;
        }
    }
    public void removeAfter(Node previous) { //removes the node after the given one
        if (previous != null && previous.getNext() != null) {
            previous.setNext(previous.getNext().getNext());
        }
    }
    public void display() { //displays all Warforged and their stats
        if (head.getNext() == null) {
            System.out.println("There are currently no Warforged.");
            return;
        }
        System.out.println("================ Active Squad ================\n");
        Node current = head.getNext();
        int position = 1;
        while (current != null) {
            System.out.println("POSITION " + position);
            System.out.println(current.getData());
            current = current.getNext();
            position++;
            System.out.println();
        }
        System.out.println("==============================================");
    }
    public Warforged findById(int id) { //returns a Warforged of a given id
        Node current = head.getNext();
        while (current != null) {
            if (current.getData().getID() == id) {
                return current.getData();
            }
            current = current.getNext();
        } //returns null if the id is unused
        return null;
    }
    public void enemyAttack(int damage) { //damages all Warforged a given amount
        if (head.getNext() == null) {
            System.out.println("There are currently no Warforged.");
            return;
        }
        //cancels method if damage is negative or 0
        if (damage <= 0) {
            System.out.println("Are you sure that is an enemy?");
            return;
        }
        Node current = head.getNext();
        Node prev = head;
        int amountDestroyed = 0;
        while (current != null) {
            //applies damage
            current.getData().takeDamage(damage);
            //check if destroyed and remove if so
            if (current.getData().isDestroyed()) {
                removeAfter(prev);
                amountDestroyed++;
                current = prev.getNext();
            } else {
                prev = current;
                current = current.getNext();
            }
        }
        System.out.println(amountDestroyed + " Warforged were destroyed by the attack.");
    }
    public void showStats() { //displays the stats of the army
        //calculate size and total health and attack in the army and strongest Warforged
        Node current = head.getNext();
        int size = 0;
        int totalHealth = 0;
        int totalPower = 0;
        Warforged strongest = (current == null) ? null : current.getData();
        while (current != null) {
            Warforged cur = current.getData();
            size++;
            totalHealth += cur.getHealth();
            totalPower += cur.getPower();
            strongest = (cur.getPower() > strongest.getPower()) ? cur : strongest;
            current = current.getNext();
        }
        String strongestName = (strongest == null) ? "N/A" : strongest.getName();
        //calculate average health in the army
        double averageHealth = (size == 0) ? 0 : (totalHealth / (double) size);
        //print all stats
        System.out.println("Active Warforged: " + size);
        System.out.println("Combined Health: " + totalHealth);
        System.out.println("Combined Attack Power: " + totalPower);
        System.out.println("Average Health: " + averageHealth);
        System.out.println("Strongest Warforged: " + strongestName);
    }
    public boolean validateStructure() {
        //check all required structures
        boolean headRef = head.equals(dummyHead);
        boolean traversalTerm = safeTraversal();
        boolean noCycle = checkForCycles();
        boolean structureStatus = headRef && traversalTerm && noCycle;
        //print results of diagnostics check
        System.out.println("========= SYSTEM DIAGNOSTICS ==========\n");
        System.out.println("Head Reference: " + boolToValidity(headRef));
        System.out.println("Traversal Termination: " + boolToValidity(traversalTerm));
        System.out.println("Cycle Detection: " + boolToValidity(noCycle));
        System.out.println("Structure Status: " + boolToValidity(structureStatus) + "\n");
        System.out.println("=======================================");
        return structureStatus;
    }
    public boolean safeTraversal() { //check whether the list safely ends at null
        Node current = head;
        int loops = 0;
        while (current != null) {
            if (loops > 100000) { //if its longer than this you have other concerns, frankly
                return false;
            }
            current = current.getNext();
            loops++;
        }
        return true;
    }
    public boolean checkForCycles() { //check if the list loops/reapets itself
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
            if (slow == fast) {
                return false;
            }
        }
        return true;
    }
    public String boolToValidity(boolean b) { //returns "VALID" if true and "INVALID" otherwise
        return (b) ? "VALID" : "INVALID";
    }
    public boolean checkValidID(int id) { //checks to see if an id is already included in the list
        //returns false if id is in use and true if it isn't
        Node current = head.getNext();
        while (current != null) {
            if (current.getData().getID() == id) {
                return false; 
            }
            current = current.getNext();
        }
        return true;
    }
}
