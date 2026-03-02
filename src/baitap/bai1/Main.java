package baitap.bai1;

public class Main {
    public static void main(String[] args) {

        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Thêm chuẩn đoán viêm họng", "10:00"));
        history.addEdit(new EditAction("Cập nhật đơn thuốc", "10:15"));
        history.addEdit(new EditAction("Sửa thông tin dị ứng thuốc", "10:30"));

        System.out.println("Hiển thị lịch sử");
        history.displayHistory();

        System.out.println("Xem chỉnh sửa gần nhất");
        System.out.println(history.getLatestEdit());

        System.out.println("Undo");
        history.undoEdit();

        System.out.println("Lịch sử sau Undo");
        history.displayHistory();
    }
}