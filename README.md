# Milestone 5 — Self-checking a class without JUnit

This project contains a small fictional help-desk ticket queue and a plain-Java self-check program. It uses no JUnit or other external libraries.

## Files

- `ticket_queue.java` — the `TicketQueue` class.
- `self_check.java` — nine checks covering normal behaviour and invalid operations.
- `final-output.txt` — output from the successful final run.
- `failure-path-test.txt` — evidence that a failing check produces a non-zero process exit status.

## Bug found and fixed

The supplied starter implementation of `next()` removed the item at `tickets.size() - 1`. That removes the newest ticket first (last-in, first-out), which is incorrect for a help-desk queue that promises first-in, first-out service.

The fix is:

```java
return tickets.remove(0);
```

This removes the oldest ticket—the one added first.

## Checks included

1. A new queue is empty.
2. Size becomes one after adding a ticket.
3. Tickets are served in first-in, first-out order.
4. Size decreases after `next()`.
5. The queue accepts exactly its capacity.
6. Adding to a full queue is rejected.
7. A blank ticket is rejected.
8. A null ticket is rejected.
9. Calling `next()` on an empty queue is rejected.

The check runner prints a PASS/FAIL line for every check and exits with status `1` if one or more checks fail.

## Compile and run

Run these commands from this directory:

```bash
javac ticket_queue.java self_check.java
java SelfCheck
```

A successful run reports **9 passed, 0 failed** and exits with status `0`.
