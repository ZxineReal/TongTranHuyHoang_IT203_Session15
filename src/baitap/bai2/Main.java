package baitap.bai2;

public class Main {
    public static void main(String[] args) {

        PatientQueue pq = new PatientQueue();

        pq.addPatient(new Patient("BN01", "Nguyễn Văn A", 25));
        pq.addPatient(new Patient("BN02", "Trần Thị B", 30));
        pq.addPatient(new Patient("BN03", "Lê Văn C", 40));

        System.out.println("Danh sách ban đầu");
        pq.displayQueue();

        System.out.println("Bệnh nhân tiếp theo");
        System.out.println(pq.peekNextPatient());

        System.out.println("Gọi khám");
        pq.callNextPatient();

        System.out.println("Danh sách sau khi gọi");
        pq.displayQueue();
    }
}
