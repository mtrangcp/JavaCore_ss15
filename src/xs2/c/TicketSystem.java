package xs2.c;

import java.util.LinkedList;
import java.util.Queue;

class Ticket {
    int ticketNumber;
    String issuedTime;

    public Ticket(int number, String time) {
        this.ticketNumber = number; this.issuedTime = time;
    }
}

public class TicketSystem {
    private Queue<Ticket> ticketQueue = new LinkedList<>();
    private int currentNumber = 0;

    public void issueTicket() {
        currentNumber++;
        ticketQueue.add(new Ticket(currentNumber, "Now"));
    }

    public Ticket callNext() {
        return ticketQueue.poll();
    }
}
