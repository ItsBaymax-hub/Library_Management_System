public class BorrowQueue {
    private static class Node {
        private BorrowRequest request;
        private Node next;

        private Node(BorrowRequest request) {
            this.request = request;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(BorrowRequest request) {
        if (request == null) {
            System.out.println("Permintaan tidak sah.");
            return;
        }

        Node newNode = new Node(request);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public BorrowRequest dequeue() {
        if (isEmpty()) {
            return null;
        }

        BorrowRequest removedRequest = front.request;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return removedRequest;
    }

    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("Tiada permintaan pinjaman dalam queue.");
            return;
        }

        System.out.println("Permintaan pinjaman (FIFO):");

        Node current = front;
        int position = 1;

        while (current != null) {
            System.out.println(position + ". " + current.request);
            current = current.next;
            position++;
        }
    }
}