package input_output;

import java.util.Scanner;

public class OutputDemo {
    public static void main(String[] args) {
        /*
         * Nhập dữ liệu:
         *   B1: Thông báo nhập (các câu lệnh xuất dữ liệu)
         *   B2: Sử dụng các phương thức của lớp Scanner (Khai báo 1 đối tượng Scanner)
         *   để lấy giá trị nhập lưu vào biến
         *       - nextLine(): lấy giá trị chuỗi nhập từ bàn phím
         *       - nextInt(): lấy giá trị số nguyên
         *       - nextFloat(): lấy giá trị số thực float
         *       - nextDouble(): lấy giá trị số thực double
         *       - nexBoolean(): lấy giá trị boolean
         *       - nextLine().charAt(0): lấy 1 ký tự
         * */
        //Khởi tạo 1 đối tượng Scanner để hỗ trợ nhập dữ liệu
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào tên sinh viên:");
        String studentName = scanner.nextLine();
        System.out.println("Nhập vào tuổi sinh viên:");
        int age = scanner.nextInt();
        System.out.printf("Tên SV: %s - Tuổi: %d\n", studentName, age);

        /*
        * 1. Nhập thông tin sinh viên gồm: mã, tên, tuổi, giới tính (boolean), địa chỉ, điểm trung bình
        * 2. In thông tin sinh viên theo định dạng:
        *   Mã SV: SV001 - Tên SV: Nguyễn Văn A
        *   Giới tính: Nam (true) - Điểm TB: 6.77
        *   Địa chỉ: Hà nội
        *
        * */
    }
}
