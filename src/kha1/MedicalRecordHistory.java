package kha1;

import java.util.Stack;

public class MedicalRecordHistory {
    private Stack<EditAction> history;

    public MedicalRecordHistory() {
        this.history = new Stack<>();
    }

    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("Đã thêm chỉnh sửa: " + action.getDescription());
    }

    public EditAction undoEdit() {
        if (!isEmpty()) {
            EditAction removed = history.pop();
            System.out.println("Hoàn tác: " + removed.getDescription());
            return removed;
        }
        System.out.println("Không có lịch sử để hoàn tác!");
        return null;
    }

    public EditAction getLatestEdit() {
        if (!isEmpty()) {
            return history.peek();
        }
        return null;
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        System.out.println("--- LỊCH SỬ ---");
        if (isEmpty()) {
            System.out.println("(Trống)");
        } else {
            for (int i = history.size() - 1; i >= 0; i--) {
                System.out.println(history.get(i));
            }
        }
        System.out.println("--------------------------------------------------");
    }

}
