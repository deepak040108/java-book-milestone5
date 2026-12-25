import java.util.ArrayList;
import java.util.List;

/**
 * A small fictional help-desk ticket queue.
 * Tickets are served in first-in, first-out (FIFO) order.
 */
class TicketQueue {
    static final int CAPACITY = 5;
    private final List<String> tickets = new ArrayList<>();

    /**
     * Adds a ticket to the end of the queue.
     *
     * @throws IllegalArgumentException if the ticket is null or blank
     * @throws IllegalStateException if the queue is full
     */
    public void add(String ticket) {
        if (ticket == null || ticket.isBlank()) {
            throw new IllegalArgumentException("Ticket must not be null or blank.");
        }
        if (tickets.size() >= CAPACITY) {
            throw new IllegalStateException("The ticket queue is full.");
        }
        tickets.add(ticket);
    }

    /**
     * Removes and returns the oldest ticket.
     *
     * @throws IllegalStateException if the queue is empty
     */
    public String next() {
        if (tickets.isEmpty()) {
            throw new IllegalStateException("The ticket queue is empty.");
        }

        // FIFO: remove index 0, the ticket that arrived first.
        return tickets.remove(0);
    }

    public int size() {
        return tickets.size();
    }

    public boolean isEmpty() {
        return tickets.isEmpty();
    }
}
