import java.util.ArrayList;

public class Pest {
    String name;
    double probability;
    ArrayList<String> affectedResources;

    Pest(String name, double probability, ArrayList<String> affectedResources) {
        this.name = name;
        this.probability = probability;
        this.affectedResources = affectedResources;
    }

    boolean appears() {
        return Math.random() < probability;
    }
}