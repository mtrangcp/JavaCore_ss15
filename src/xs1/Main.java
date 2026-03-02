package xs1;

public class Main {
    public static void main(String[] args) {
        EmergencyCaseQueue system = new EmergencyCaseQueue();

        system.addCase(new EmergencyCase("Nguyễn Văn A"));
        system.addCase(new EmergencyCase("Trần Thị B"));

        EmergencyCase currentCase = system.getNextCase();

        currentCase.addStep(new TreatmentStep("Tiếp nhận tại sảnh", "08:00"));
        currentCase.addStep(new TreatmentStep("Đo huyết áp", "08:05"));
        currentCase.addStep(new TreatmentStep("Tiêm thuốc giảm đau (Nhầm)", "08:10"));

        currentCase.undoStep();

        currentCase.addStep(new TreatmentStep("Truyền nước biển", "08:12"));
        currentCase.displaySteps();

        system.getNextCase();
    }
}
