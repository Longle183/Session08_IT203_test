import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Student> studentList = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    break;
                case 5:
                    System.out.println(" Thoát chương trình!");
                    break;
                default:
                    System.out.println(" Chức năng không hợp lệ!");
            }
        } while (choice != 5);
    }

    static void showMenu() {
        System.out.println("===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
        System.out.println("1. Nhập danh sách sinh viên");
        System.out.println("2. Hiển thị danh sách sinh viên");
        System.out.println("3. Tìm kiếm sinh viên theo Học lực");
        System.out.println("4. Sắp xếp theo học lực giảm dần");
        System.out.println("5. Thoát");
        System.out.println("==================================");
    }

    static void inputStudents() {
        System.out.print("Nhập số lượng sinh viên: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Sinh viên " + (i + 1));

            System.out.print("Mã SV: ");
            String id = scanner.nextLine();

            System.out.print("Họ tên: ");
            String name = scanner.nextLine();

            System.out.print("Điểm TB: ");
            double score = Double.parseDouble(scanner.nextLine());

            Student sv = new Student(id, name, score);
            studentList.add(sv);
        }
    }

    static void displayStudents() {
        if (studentList.isEmpty()) {
            System.out.println(" Danh sách rỗng!");
            return;
        }

        for (Student sv : studentList) {
            System.out.println(sv);
        }
    }


    static void searchByRank() {
        System.out.print("Nhập học lực cần tìm (Gioi / Kha / Trung Binh): ");
        String rank = scanner.nextLine();

        boolean found = false;
        for (Student sv : studentList) {
            if (sv.getRank().equalsIgnoreCase(rank)) {
                System.out.println(sv);
                found = true;
            }
        }

        if (!found) {
            System.out.println(" Không tìm thấy sinh viên phù hợp!");
        }
    }
}