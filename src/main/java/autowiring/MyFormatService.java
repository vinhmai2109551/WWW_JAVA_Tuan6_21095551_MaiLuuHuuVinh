package autowiring;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class MyFormatService {
    private MyFormatter formatter;

    // Sử dụng @Qualifier để chỉ định bean cụ thể khi có nhiều bean cùng loại
    @Autowired
    public MyFormatService(@Qualifier("myNumberFormatter") MyFormatter formatter) {
        this.formatter = formatter;
    }

    public void printFormat() {
        System.out.println(formatter.format());

    }
}