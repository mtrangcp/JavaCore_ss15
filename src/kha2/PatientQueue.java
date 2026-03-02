package kha2;

import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {
    private Queue<Patient> queue;

    public PatientQueue() {
        this.queue = new LinkedList<>();
    }

    public void addPatient(Patient p) {
        queue.add(p);
        System.out.println("Đã tiếp nhận bệnh nhân: " + p.getName());
    }

    // Dequeue
    public Patient callNextPatient() {
        if (!isEmpty()) {
            Patient p = queue.poll();
            System.out.println("Mời bệnh nhân " + p.getName() + " vào phòng khám.");
            return p;
        }
        System.out.println("Hiện tại không có bệnh nhân nào đang chờ.");
        return null;
    }

    public Patient peekNextPatient() {
        if (!isEmpty()) {
            return queue.peek();
        }
        return null;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        System.out.println("\n--- DANH SÁCH BỆNH NHÂN ĐANG CHỜ ---");
        if (isEmpty()) {
            System.out.println("Hàng đợi trống.");
        } else {
            for (Patient p : queue) {
                System.out.println(p);
            }
        }
        System.out.println("----------------------------------------------------------\n");
    }
}
