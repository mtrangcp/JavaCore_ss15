package xs2.a;

import java.util.LinkedList;
import java.util.Queue;

class Patient {
    String id, name, gender;
    int age;

    public Patient(String id, String name, int age, String gender) {
        this.id = id; this.name = name; this.age = age; this.gender = gender;
    }
}

public class PatientWaitingQueue {
    private Queue<Patient> waitingQueue = new LinkedList<>();

    public void addPatient(Patient p) {
        waitingQueue.add(p);
    }

    public Patient callNext() {
        return waitingQueue.poll();
    }

    public int getTotalPatients() {
        return waitingQueue.size();
    }
}
