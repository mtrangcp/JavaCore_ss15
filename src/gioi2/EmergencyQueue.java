package gioi2;

import java.util.PriorityQueue;

public class EmergencyQueue {
    private PriorityQueue<EmergencyPatient> queue;

    public EmergencyQueue() {
        this.queue = new PriorityQueue<>();
    }

    public void addPatient(EmergencyPatient p) {
        queue.add(p);
        System.out.println(">>> Tiếp nhận: " + p.getName() + " (Mức độ: " + p.getPriority() + ")");
    }

    public EmergencyPatient callNextPatient() {
        if (!queue.isEmpty()) {
            EmergencyPatient p = queue.poll();
            System.out.println("!!! MỜI BÁC SĨ KHÁM: " + p.toString());
            return p;
        }
        System.out.println("Hàng đợi trống.");
        return null;
    }

    public void displayQueue() {
        System.out.println("\n--- DANH SÁCH CHỜ KHÁM ---");
        if (queue.isEmpty()) {
            System.out.println("Trống.");
        } else {
            PriorityQueue<EmergencyPatient> temp = new PriorityQueue<>(queue);
            while (!temp.isEmpty()) {
                System.out.println(temp.poll());
            }
        }
        System.out.println("--------------------------\n");
    }
}
