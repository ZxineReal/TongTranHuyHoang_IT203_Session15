package baitap.bai1;

import java.util.Stack;

public class MedicalRecordHistory {
    private Stack<EditAction> history = new Stack<>();

    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("Đã thêm chỉnh sửa: " + action.getDescription());
    }

    public EditAction undoEdit() {
        if (!history.isEmpty()) {
            EditAction removed = history.pop();
            System.out.println("Đã undo: " + removed.getDescription());
            return removed;
        } else {
            System.out.println("Không có chỉnh sửa nào để undo.");
            return null;
        }
    }

    public EditAction getLatestEdit() {
        if (!history.isEmpty()) {
            return history.peek();
        } else {
            System.out.println("Stack đang rỗng.");
            return null;
        }
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("Lịch sử chỉnh sửa trống.");
        } else {
            System.out.println("Danh sách chỉnh sửa:");
            for (int i = history.size() - 1; i >= 0; i--) {
                System.out.println(history.get(i));
            }
        }
    }
}