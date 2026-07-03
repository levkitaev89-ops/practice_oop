import java.util.ArrayList;

public class Mouse extends Pest {
    public Mouse() {
        super("Мыши", 0.22, new ArrayList<String>() {{
            add("Продукты");
            add("Одежда");
        }});
    }
}