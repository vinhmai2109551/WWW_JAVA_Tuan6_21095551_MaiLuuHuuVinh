package autowiring;
import org.springframework.stereotype.Component;

@Component
public class MyNumberFormatter implements MyFormatter {
    @Override
    public String format() {
        return "MyNumberFormatter";
    }
}