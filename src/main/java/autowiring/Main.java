package autowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        // Kiểm tra XML Autowiring
        System.out.println("--- XML Autowiring ---");
        ApplicationContext autowireContext = new ClassPathXmlApplicationContext("autowiring.xml");
        Department deptByName = (Department) autowireContext.getBean("departmentByName");
        System.out.println("Autowire byName: " + deptByName);
        Department deptByType = (Department) autowireContext.getBean("departmentByType");
        System.out.println("Autowire byType: " + deptByType);
        Department deptByConstructor = (Department) autowireContext.getBean("departmentByConstructor");
        System.out.println("Autowire by constructor: " + deptByConstructor);
        ((ClassPathXmlApplicationContext) autowireContext).close();

        // Kiểm tra Giải quyết Xung đột
//        System.out.println("\n--- Autowired Disambiguation ---");
//        ApplicationContext disambiguationContext = new ClassPathXmlApplicationContext("disambiguation.xml");
//        MyFormatService service = disambiguationContext.getBean(MyFormatService.class);
//        service.printFormat();
//        ((ClassPathXmlApplicationContext) disambiguationContext).close();
    }
}
