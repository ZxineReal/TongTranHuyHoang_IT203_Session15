package baitap.bai5;

import baitap.bai2.Patient;

public class Main {
    public static void main(String[] args) {
        EmergencyCaseQueue queue = new EmergencyCaseQueue();

        Patient p1 = new Patient("BN01", "Nguyễn Văn A", 35);
        Patient p2 = new Patient("BN02", "Trần Thị B", 28);

        EmergencyCase case1 = new EmergencyCase(p1);
        EmergencyCase case2 = new EmergencyCase(p2);

        queue.addCase(case1);
        queue.addCase(case2);

        EmergencyCase current = queue.getNextCase();

        current.addStep(new TreatmentStep("Tiếp nhận", "10:00"));
        current.addStep(new TreatmentStep("Chẩn đoán", "10:10"));
        current.addStep(new TreatmentStep("Điều trị", "10:20"));

        System.out.println("Các bước hiện tại");
        current.displaySteps();

        System.out.println("Undo bước gần nhất");
        current.undoStep();

        System.out.println("Sau khi Undo");
        current.displaySteps();
    }
}