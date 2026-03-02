package gioi1;

public class Main {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();

        System.out.println("--- KIỂM TRA QUY TRÌNH 1 ---");
        String[] process1 = {"PUSH", "PUSH", "POP", "POP"};
        checker.checkProcess(process1);

        System.out.println("\n--- KIỂM TRA QUY TRÌNH 2 ---");
        String[] process2 = {"PUSH", "POP", "POP"};
        checker.checkProcess(process2);

        System.out.println("\n--- KIỂM TRA QUY TRÌNH 3 ---");
        String[] process3 = {"PUSH", "PUSH", "POP"};
        checker.checkProcess(process3);
    }
}
