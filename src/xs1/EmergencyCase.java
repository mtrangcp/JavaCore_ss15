package xs1;

import java.util.Stack;

public class EmergencyCase {
    private String patientName;
    private Stack<TreatmentStep> steps;

    public EmergencyCase(String patientName) {
        this.patientName = patientName;
        this.steps = new Stack<>();
    }

    public void addStep(TreatmentStep step) {
        steps.push(step);
        System.out.println("-> Đã thực hiện: " + step.getDescription() + " cho BN " + patientName);
    }

    public TreatmentStep undoStep() {
        if (!steps.isEmpty()) {
            TreatmentStep removed = steps.pop();
            System.out.println("<- Đã hoàn tác bước: " + removed.getDescription());
            return removed;
        }
        System.out.println("Chưa có bước nào để hoàn tác!");
        return null;
    }

    public void displaySteps() {
        System.out.println("Lịch sử xử lý của " + patientName + ":");
        if (steps.isEmpty()) System.out.println(" (Trống)");
        for (int i = steps.size() - 1; i >= 0; i--) {
            System.out.println("   " + steps.get(i));
        }
    }

    public String getPatientName() { return patientName; }

}
