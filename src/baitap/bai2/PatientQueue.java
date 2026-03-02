package baitap.bai2;

import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {
    private Queue<Patient> queue = new LinkedList<>();
    public void addPatient(Patient p) {
        queue.offer(p);
        System.out.println("Đã thêm bệnh nhân: " + p.getName());
    }

    public Patient callNextPatient() {
        if (!queue.isEmpty()) {
            Patient p = queue.poll();
            System.out.println("Đang khám: " + p.getName());
            return p;
        } else {
            System.out.println("Không có bệnh nhân nào trong hàng đợi.");
            return null;
        }
    }

    public Patient peekNextPatient() {
        if (!queue.isEmpty()) {
            return queue.peek();
        } else {
            System.out.println("Hàng đợi rỗng.");
            return null;
        }
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Danh sách bệnh nhân trống.");
        } else {
            System.out.println("Danh sách bệnh nhân đang chờ:");
            for (Patient p : queue) {
                System.out.println(p);
            }
        }
    }
}
