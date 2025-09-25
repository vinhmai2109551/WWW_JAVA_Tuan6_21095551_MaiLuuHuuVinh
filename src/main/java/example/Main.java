package example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        // 1. Kiểm tra XML-Based Configuration
        System.out.println("--- XML-Based Configuration ---");
        ApplicationContext xmlContext = new ClassPathXmlApplicationContext("beans_exp.xml");
        Student studentXml1 = (Student) xmlContext.getBean("student1");
        System.out.println("XML (Setter): " + studentXml1);
        Student studentXml2 = (Student) xmlContext.getBean("student2");
        System.out.println("XML (Setter Object): " + studentXml2);
        Student studentXml3 = (Student) xmlContext.getBean("student3");
        System.out.println("XML (Constructor): " + studentXml3);
        ((ClassPathXmlApplicationContext) xmlContext).close();

        // 2. Kiểm tra Annotation-Based Configuration
        System.out.println("\n--- Annotation-Based Configuration ---");
        ApplicationContext annotationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Student studentAnnotated = annotationContext.getBean(Student.class);
        System.out.println("Annotation-Based: " + studentAnnotated);
        ((ClassPathXmlApplicationContext) annotationContext).close();
    }
}