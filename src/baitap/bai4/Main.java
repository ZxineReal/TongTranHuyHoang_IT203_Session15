package baitap.bai4;

public class Main {
    public static void main(String[] args) {

        EmergencyQueue queue = new EmergencyQueue();

        queue.addPatient(new EmergencyPatient("BN01", "Nguyễn Văn A", 2));
        queue.addPatient(new EmergencyPatient("BN02", "Trần Thị B", 1));
        queue.addPatient(new EmergencyPatient("BN03", "Lê Văn C", 2));
        queue.addPatient(new EmergencyPatient("BN04", "Phạm Thị D", 1));

        queue.displayQueue();

        System.out.println("Gọi khám");
        System.out.println(queue.callNextPatient());
        System.out.println(queue.callNextPatient());
        System.out.println(queue.callNextPatient());
        System.out.println(queue.callNextPatient());
    }
}