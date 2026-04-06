class Person{
    protected String name;
    protected String dob; 

    public Person(String name){
       this.name = name;
    }
}
class Employee extends Person{
    protected double salary;

    public Employee(String name){
        super(name);
        System.out.println("2.Employee is created");
    }
}
class Manager extends Employee{
    protected String department;

    public Manager(String name){
        super(name);
        System.out.println("3. Manager is created");
    }
}

public class Main {
    public static void main(String[] args) {
        Manager m = new Manager();
    }
}

/*
KET QUA:
1.Person is created
2.Employee is created
3. Manager is created

+ NANG CAO:
- Có báo lỗi. Vì: Ban đâu khi lớp Cha hàm Khơi tạo rỗng nên khi lớp Manager, Employee khi khởi tạo được java tự động cho thêm super(): rỗng --> gọi lớp Cha (Person)
Những khi lớp Cha (Person) có hàm khởi tạo: public Person(String name) --> khác rỗng, mà lớp con: Manager, Employee vẫn được java cho super(): rỗng 
--> đứt gẫy, ném, gây ra lỗi
--> Sửa: cho name vào lớp con bằng cách gọi super(name)

*/