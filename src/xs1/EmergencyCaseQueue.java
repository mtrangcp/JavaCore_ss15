package xs1;

import java.util.LinkedList;
import java.util.Queue;

public class EmergencyCaseQueue {
    private Queue<EmergencyCase> cases;

    public EmergencyCaseQueue() {
        this.cases = new LinkedList<>();
    }

    public void addCase(EmergencyCase c) {
        cases.add(c);
        System.out.println("Hệ thống: Tiếp nhận ca cấp cứu của BN " + c.getPatientName());
    }

    public EmergencyCase getNextCase() {
        if (!cases.isEmpty()) {
            EmergencyCase c = cases.poll();
            System.out.println("\n--- BẮT ĐẦU XỬ LÝ CA: " + c.getPatientName() + " ---");
            return c;
        }
        return null;
    }

}
