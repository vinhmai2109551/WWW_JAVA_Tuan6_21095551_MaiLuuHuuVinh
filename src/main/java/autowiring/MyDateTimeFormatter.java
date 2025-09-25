package autowiring;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // Đánh dấu là bean ưu tiên
public class MyDateTimeFormatter implements MyFormatter {
    @Override
    public String format() {
        return "MyDateTimeFormatter";
    }
}