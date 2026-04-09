public class MyStack {
    Node top;

    public boolean isEmpty() {
        return top == null;
    }

    public void push(String data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    public String pop() {
        if (isEmpty()) {
            return null;
        }

        String value = top.data;
        top = top.next;
        return value;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }

        return top.data;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("No transactions.");
            return;
        }

        Node current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}