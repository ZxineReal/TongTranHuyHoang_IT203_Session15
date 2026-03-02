package baitap.bai5;

import java.util.LinkedList;
import java.util.Queue;

public class EmergencyCaseQueue {
    private Queue<EmergencyCase> cases = new LinkedList<>();

    public void addCase(EmergencyCase c) {
        cases.offer(c);
        System.out.println("Đã tiếp nhận bệnh nhân: " + c.getPatient().getName());
    }

    public EmergencyCase getNextCase() {
        if (!cases.isEmpty()) {
            return cases.poll();
        } else {
            System.out.println("Không còn ca cấp cứu.");
            return null;
        }
    }
}
