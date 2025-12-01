package variable;

public class Demo {
    public static void main(String[] args) {
        /*
        * Syntax:
        * - Khai báo biến:
        *   Datatype vairableName;
        * - Khai báo và khởi tạo giá trị cho biến
        *   Datatype variableName = value;
        * - Khai báo và khởi tạo giá trị cho các biến cùng kiểu dữ liệu
        * */
        // 1. Khai báo các biến mã sinh viên, tên sinh viên, tuổi
        String studentId;
        String studentName;
        int age;
        // 2. Khởi tạo giá trị cho các biến mã sinh viên, tên sinh viên, tuổi
        studentId = "SV001";
        studentName = "Nguyễn Văn A";
        age = 18;
        // 3. Khai báo và khởi tạo giá trị cho các biến: giới tính, trạng thái sinh viên, địa chỉ
        char sex = 'M';
        boolean status = true;
        String address = "Hà Nội";
        //4. Khai báo và khởi tạo giá trị cho nhiều biến cùng kiểu dữ liệu
        /*
        *   Casting:
        *       - Thấp --> Cao: implicit - Ngầm định
        *       - Cao --> Thấp: explicit - Tường minh
        *       double --> float
        * */
        float html = 8.5F, css = 6.5F, javascript = 3.2F;
        float numbers = 10;
        //Khai báo hằng số điểm qua môn là 5
        final float MARK_PASS=5;
    }
}
