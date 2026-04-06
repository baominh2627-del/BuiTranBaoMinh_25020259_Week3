
class MathUtils{
    public int sum(int a, int b) {
        return a + b;
    }
}
class AdvancedMath extends MathUtils{
    public int sum(int a, int b){ // Override
        return a + b + 10;
    }
    public double sum(double a, double b){
        return a + b;
    }
}

public class Main {
    public static void main(String[] args) {
        MathUtils m = new AdvancedMath();
        System.out.println(m.sum(5, 5)); // A: 
        System.out.println(m.sum(5.5, 5.5)); // B
    }
}

/*
1. 
(A): 20
Vì:
- Cơ chế Liên kết động (Dynamic Binding) - điều phối phương thức động
- Để gọi ra hàm được ghi đè (Overriden method) kiểu đối tượng thực tế (Actual Object Type)
(Actual Object Type chính là đối tượng được khởi tạo trong bộ nhớ Heap: "new AdvancedMath")
- gọi hàm sum(inta, int b){
return a + b + 10
} -- > 20
2. "Khởi tạo lớp Con những Khai báo Lớp Cha"
- Cơ chế liên kết tĩnh (Static Binding) hay kiểm tra lúc biên dịch (Compile-time) dựa trên kiểu tham chiếu
- Trình biên dịch Java sẽ nhìn vào Lớp Cha (MathUtils) tìm có hàm sum() không
- Thấy hàm sum(int a, int b) --> không nhận kiểu double --> Lỗi
+ Cách sửa: 
- C1: Sửa khai báo --> Về đúng kiểu lớp Con 
AdvancedMath m = new AdvancedMath();
- C2: Downcasting (Ép ngược lại) ngay trong lúc gọi hàm
MathUtils m = new AdvancedMath();
(AdvancedMath)m.sum(5.5, 5.5);


"Gọi hàm nào (có lỗi hay không) là do lớp Cha quyết định. Nhưng chạy như thế nào (kết quả ra sao) là do lớp Con quyết định".
*/
