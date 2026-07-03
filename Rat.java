import java.util.ArrayList;

public class Rat extends Pest {
    public Rat() {
        super("Крысы", 0.22, new ArrayList<String>() {{
            add("Продукты");
            add("Мыло");
        }});
    }
}