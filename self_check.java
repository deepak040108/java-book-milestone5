/**
 * Plain-Java self-checks for TicketQueue. No JUnit or external libraries.
 * The process exits with status 1 if any check fails.
 */
class SelfCheck {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("Self-check for TicketQueue (fictional help-desk tickets)");

        check("a new queue is empty", () -> {
            TicketQueue queue = new TicketQueue();
            return queue.isEmpty() && queue.size() == 0;
        });

        check("size is 1 after one add", () -> {
            TicketQueue queue = new TicketQueue();
            queue.add("Printer is offline");
            return queue.size() == 1;
        });

        check("serving order is first-in, first-out", () -> {
            TicketQueue queue = new TicketQueue();
            queue.add("Ticket A");
            queue.add("Ticket B");
            return "Ticket A".equals(queue.next())
                    && "Ticket B".equals(queue.next());
        });

        check("size decreases after next()", () -> {
            TicketQueue queue = new TicketQueue();
            queue.add("Ticket A");
            queue.add("Ticket B");
            queue.next();
            return queue.size() == 1;
        });

        check("queue accepts exactly its capacity", () -> {
            TicketQueue queue = new TicketQueue();
            for (int i = 1; i <= TicketQueue.CAPACITY; i++) {
                queue.add("Ticket " + i);
            }
            return queue.size() == TicketQueue.CAPACITY;
        });

        checkThrows("adding to a full queue is rejected", IllegalStateException.class, () -> {
            TicketQueue queue = new TicketQueue();
            for (int i = 1; i <= TicketQueue.CAPACITY; i++) {
                queue.add("Ticket " + i);
            }
            queue.add("One too many");
        });

        checkThrows("blank ticket is rejected", IllegalArgumentException.class, () -> {
            TicketQueue queue = new TicketQueue();
            queue.add("   ");
        });

        checkThrows("null ticket is rejected", IllegalArgumentException.class, () -> {
            TicketQueue queue = new TicketQueue();
            queue.add(null);
        });

        checkThrows("next() on an empty queue is rejected", IllegalStateException.class, () -> {
            TicketQueue queue = new TicketQueue();
            queue.next();
        });

        System.out.println(passed + " passed, " + failed + " failed, "
                + (passed + failed) + " checks in total.");

        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(String description, Check check) {
        try {
            if (check.run()) {
                passed++;
                System.out.println("PASS  " + description);
            } else {
                failed++;
                System.out.println("FAIL  " + description);
            }
        } catch (Throwable error) {
            failed++;
            System.out.println("FAIL  " + description + " ("
                    + error.getClass().getSimpleName() + ": " + error.getMessage() + ")");
        }
    }

    private static void checkThrows(String description,
                                    Class<? extends Throwable> expected,
                                    Action action) {
        try {
            action.run();
            failed++;
            System.out.println("FAIL  " + description + " (no exception was thrown)");
        } catch (Throwable actual) {
            if (expected.isInstance(actual)) {
                passed++;
                System.out.println("PASS  " + description);
            } else {
                failed++;
                System.out.println("FAIL  " + description + " (expected "
                        + expected.getSimpleName() + " but got "
                        + actual.getClass().getSimpleName() + ")");
            }
        }
    }

    @FunctionalInterface
    private interface Check {
        boolean run() throws Exception;
    }

    @FunctionalInterface
    private interface Action {
        void run() throws Exception;
    }
}
