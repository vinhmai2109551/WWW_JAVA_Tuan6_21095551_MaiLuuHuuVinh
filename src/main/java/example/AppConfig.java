package example;

import org.springframework.context.annotation.Configuration;

@Configuration // Cho Spring biết đây là lớp cấu hình
public class AppConfig {
//    @Bean // Tạo và quản lý một bean Class_
    public Class_ classBean() {
        Class_ class_ = new Class_();
        class_.setClassId("DHKTPM18A");
        class_.setClassName("Dai Hoc Ky Thuat Phan Mem 18A");
        return class_;
    }

//    @Bean // Tạo và quản lý một bean Student, tiêm Class_ vào
    public Student studentBean() {
        // Gọi phương thức @Bean khác để tiêm phụ thuộc
        return new Student(201, "Tran Van C", classBean());
    }

}
