package kha1;

public class Main {
    public static void main(String[] args) {
        MedicalRecordHistory manager = new MedicalRecordHistory();

        manager.addEdit(new EditAction("Cập nhật nhịp tim", "08:00"));
        manager.addEdit(new EditAction("Thay đổi đơn thuốc", "08:15"));
        manager.addEdit(new EditAction("Thêm ghi chú dị ứng", "08:30"));

        manager.displayHistory();

        System.out.println("Chỉnh sửa mới nhất hiện tại: " + manager.getLatestEdit());

        manager.undoEdit();

        manager.displayHistory();
    }
}
