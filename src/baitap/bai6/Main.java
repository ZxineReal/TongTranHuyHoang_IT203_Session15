package baitap.bai6;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientWaitingQueue patientQueue = new PatientWaitingQueue();
        MedicalRecordHistory recordHistory = new MedicalRecordHistory("REC001");
        TicketSystem ticketSystem = new TicketSystem();
        UndoManager undoManager = new UndoManager(5);

        int choice;

        do {
            System.out.println("===== HỆ THỐNG QUẢN LÝ BỆNH VIỆN =====");
            System.out.println("1. Thêm bệnh nhân chờ khám");
            System.out.println("2. Gọi bệnh nhân khám");
            System.out.println("3. Thêm chỉnh sửa bệnh án");
            System.out.println("4. Undo chỉnh sửa bệnh án");
            System.out.println("5. Phát số khám");
            System.out.println("6. Gọi số khám");
            System.out.println("7. Thêm thao tác nhập liệu");
            System.out.println("8. Undo thao tác nhập liệu");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập ID: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập tuổi: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nhập giới tính: ");
                    String gender = sc.nextLine();

                    patientQueue.addPatient(new Patient(id, name, age, gender));
                    System.out.println("Đã thêm bệnh nhân.");
                    break;

                case 2:
                    Patient p = patientQueue.callNextPatient();
                    if (p != null)
                        System.out.println("Đang khám: " + p);
                    else
                        System.out.println("Không có bệnh nhân.");
                    break;

                case 3:
                    System.out.print("Nhập nội dung chỉnh sửa: ");
                    String desc = sc.nextLine();
                    System.out.print("Nhập người chỉnh sửa: ");
                    String editor = sc.nextLine();
                    System.out.print("Nhập thời gian: ");
                    String time = sc.nextLine();

                    recordHistory.addEdit(new EditAction(desc, editor, time));
                    System.out.println("Đã thêm chỉnh sửa.");
                    break;

                case 4:
                    EditAction undone = recordHistory.undoEdit();
                    if (undone != null)
                        System.out.println("Đã undo: " + undone);
                    else
                        System.out.println("Không có chỉnh sửa để undo.");
                    break;

                case 5:
                    System.out.print("Nhập thời gian phát số: ");
                    String t = sc.nextLine();
                    ticketSystem.issueTicket(t);
                    System.out.println("Đã phát số.");
                    break;

                case 6:
                    Ticket ticket = ticketSystem.callNext();
                    if (ticket != null)
                        System.out.println("Đang gọi: " + ticket);
                    else
                        System.out.println("Không còn số.");
                    break;

                case 7:
                    System.out.print("Tên trường: ");
                    String field = sc.nextLine();
                    System.out.print("Giá trị cũ: ");
                    String oldValue = sc.nextLine();
                    System.out.print("Giá trị mới: ");
                    String newValue = sc.nextLine();
                    System.out.print("Thời gian: ");
                    String actionTime = sc.nextLine();

                    undoManager.addAction(
                            new InputAction(field, oldValue, newValue, actionTime)
                    );

                    System.out.println("Đã thêm thao tác.");
                    break;

                case 8:
                    InputAction action = undoManager.undo();
                    if (action != null)
                        System.out.println("Đã hoàn tác: " + action);
                    else
                        System.out.println("Không có thao tác để undo.");
                    break;

                case 0:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 0);
    }
}
