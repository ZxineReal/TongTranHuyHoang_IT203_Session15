package baitap.bai4;

import java.util.LinkedList;
import java.util.Queue;

public class EmergencyQueue {
    private Queue<EmergencyPatient> emergencyQueue = new LinkedList<>();
    private Queue<EmergencyPatient> normalQueue = new LinkedList<>();

    public void addPatient(EmergencyPatient p) {
        if (p.getPriority() == 1) {
            emergencyQueue.offer(p);
            System.out.println("Đã thêm bệnh nhân cấp cứu: " + p.getName());
        } else {
            normalQueue.offer(p);
            System.out.println("Đã thêm bệnh nhân thường: " + p.getName());
        }
    }

    public EmergencyPatient callNextPatient() {
        if (!emergencyQueue.isEmpty()) {
            return emergencyQueue.poll();
        }

        if (!normalQueue.isEmpty()) {
            return normalQueue.poll();
        }

        System.out.println("Không còn bệnh nhân.");
        return null;
    }

    public void displayQueue() {

        System.out.println("Danh sách CẤP CỨU");
        for (EmergencyPatient p : emergencyQueue) {
            System.out.println(p);
        }

        System.out.println("Danh sách THÔNG THƯỜNG");
        for (EmergencyPatient p : normalQueue) {
            System.out.println(p);
        }
    }
}