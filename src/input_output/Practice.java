package input_output;

import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        /*
         * 1. Nhập thông tin sinh viên gồm: mã, tên, tuổi, giới tính (boolean), địa chỉ, điểm trung bình
         * 2. In thông tin sinh viên theo định dạng:
         *   Mã SV: SV001 - Tên SV: Nguyễn Văn A
         *   Giới tính: Nam (true) - Điểm TB: 6.77
         *   Địa chỉ: Hà nội
         *  Convert từ String sang các kiểu dữ liệu khác:
         *      String --> int: Integer.parseInt("String")
         *      String --> float: Float.parseFloat("String")
         *      String --> double: Double.parseDouble("String")
         *      String --> boolean: Boolean.parseBoolean("String")
         *
         * */
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào mã sinh viên:");
        String studentId = scanner.nextLine();
        System.out.println("Nhập vào tên sinh viên:");
        String studentName = scanner.nextLine();
        System.out.println("Nhập vào tuổi sinh viên:");
//        int age = scanner.nextInt();
        int age = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào giới tính sinh viên:");
//        boolean sex = scanner.nextBoolean();
        boolean sex = Boolean.parseBoolean(scanner.nextLine());
        //Xóa phím enter trong bộ nhớ đệm vào
//        scanner.nextLine();
        System.out.println("Nhập vào địa chỉ của sinh viên:");
        String address = scanner.nextLine();
        System.out.println("Nhập vào điểm trung bình của sinh viên:");
//        float avgMark = scanner.nextFloat();
        float avgMark = Float.parseFloat(scanner.nextLine());
        //In thông tin sinh viên
//        System.out.println("Mã SV: " + studentId + " - Tên SV: " + studentName + " - Tuổi: " + age);
        System.out.printf("Mã SV: %s - Tên SV: %s - Tuổi: %d\n", studentId, studentName, age);
        /*
         * Toán tử so sánh: > , < , >=, <=, !=, ==
         * */
        System.out.printf("Giới tính: %s - Điểm TB: %.2f\n", sex ? "Nam" : "Nữ", avgMark);
        System.out.println("Địa chỉ: " + address);
    }
}
