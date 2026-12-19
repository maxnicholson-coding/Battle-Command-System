public class Node {
    private Warforged data;
    private Node next;
    public Node (Warforged robot) {
        data = robot;
        next = null;
    }
    public Warforged getData() { //returns the Warforged associated with this node
        return data;
    }
    public Node getNext() { //returns the next node
        return next;
    }
    public void setNext(Node n) { //sets the next node in line
        next = n;
    }
}
