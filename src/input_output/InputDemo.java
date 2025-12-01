package input_output;

import org.w3c.dom.ls.LSOutput;

public class InputDemo {
    /*
    *   Các câu lệnh xuất dữ liệu:
    *       System.out.print("message"): in thông báo message, con trỏ nằm cuối nội dung thông báo
    *       System.out.println("message"): in message, sau khi in xong thì sẽ xuống dòng
    *       System.out.printf("control String", value1, value2,...): in chuỗi có định dạng
    *       int: %d
    *       float, double: %f (%.2f: in 2 số thập phân)
    *       char: %c
    *       String: %s
    *       boolean: %b
    *       \n: Xuống dòng
    *       \t: Lùi vào 1 tab
    * */
    public static void main(String[] args) {
        System.out.print("Xin chào các bạn.");
        System.out.println("Chúc các bạn luôn vui vẻ");
        String studentName = "Nguyễn Văn A";
        int age = 18;
        System.out.printf("Sinh viên %s có %d tuổi\n",studentName,age);
    }
}
