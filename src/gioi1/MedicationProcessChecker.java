package gioi1;

import java.util.Stack;

public class MedicationProcessChecker {
    private Stack<String> stack;

    public MedicationProcessChecker() {
        this.stack = new Stack<>();
    }

    public boolean checkProcess(String[] actions) {
        reset();

        for (int i = 0; i < actions.length; i++) {
            String action = actions[i].toUpperCase();

            if (action.equals("PUSH")) {
                stack.push("Medicine_" + (stack.size() + 1));
                System.out.println("Thao tác " + (i + 1) + ": Phát thuốc (PUSH) -> Thành công.");
            }
            else if (action.equals("POP")) {
                if (stack.isEmpty()) {
                    System.out.println("LỖI tại thao tác " + (i + 1) + ": Không thể hoàn tất (POP) vì chưa phát thuốc!");
                    return false;
                }
                stack.pop();
                System.out.println("Thao tác " + (i + 1) + ": Hoàn tất thuốc (POP) -> Thành công.");
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("LỖI: Ca trực kết thúc nhưng vẫn còn " + stack.size() + " thuốc chưa hoàn tất!");
            return false;
        }

        System.out.println("KẾT QUẢ: Quy trình hoàn toàn hợp lệ.");
        return true;
    }

    public void reset() {
        stack.clear();
    }

}
