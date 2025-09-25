package bai1;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main  {
    public static void main(String[] args) {
        // Tải cấu hình Spring từ tệp beans.xml
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // Lấy các bean từ container và sử dụng chúng
        // Ví dụ cho Setter Injection
        Employee employeeSetter = (Employee) context.getBean("employeeSetter");
        System.out.println("Employee (Setter Injection): " + employeeSetter);

        // Ví dụ cho Constructor Injection
        Employee employeeConstructor = (Employee) context.getBean("employeeConstructor");
        System.out.println("Employee (Constructor Injection): " + employeeConstructor);

        // Đóng ApplicationContext khi hoàn tất
        ((ClassPathXmlApplicationContext) context).close();
    }
}
