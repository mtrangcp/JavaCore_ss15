package kha2;

public class Main {
    public static void main(String[] args) {
        PatientQueue clinic = new PatientQueue();

        clinic.addPatient(new Patient("BN01", "Nguyễn Văn A", 20));
        clinic.addPatient(new Patient("BN02", "Trần Thị B", 45));
        clinic.addPatient(new Patient("BN03", "Lê Văn C", 10));

        clinic.displayQueue();

        Patient next = clinic.peekNextPatient();
        if (next != null) {
            System.out.println("Bệnh nhân chuẩn bị đến lượt: " + next.getName());
        }

        clinic.callNextPatient();

        clinic.displayQueue();

        clinic.callNextPatient();
        clinic.displayQueue();
    }
}