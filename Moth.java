import java.util.ArrayList;

public class Moth extends Pest {
    public Moth() {
        super("Моль", 0.15, new ArrayList<String>() {{
            add("Мыло");
            add("Одежда");
        }});
    }
}