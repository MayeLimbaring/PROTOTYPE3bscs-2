import java.util.HashMap;
import java.util.Map;

class AnimalRegistry {
    private Map<String, Animal> prototypes = new HashMap<>();

    public AnimalRegistry() {
        prototypes.put("sheep", new Sheep(4, "Baa", "Grass"));
        prototypes.put("cow", new Cow(4, "Moo", "Grass"));
        prototypes.put("horse", new Horse(4, "Neigh", "Hay", "Brown"));
    }

    public Animal createSheep(String name) {
        Sheep sheep = (Sheep) prototypes.get("sheep").clone();
        sheep.setName(name);
        return sheep;
    }

    public Animal createCow() {
        return prototypes.get("cow").clone();
    }

    public Animal createHorse() {
        return prototypes.get("horse").clone();
    }
}