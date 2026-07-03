import java.util.ArrayList;

public class Cockroach extends Pest {
    public Cockroach() {
        super("Тараканы", 0.15, new ArrayList<String>() {{
            add("Стройматериалы");
            add("Одежда");
        }});
    }
}