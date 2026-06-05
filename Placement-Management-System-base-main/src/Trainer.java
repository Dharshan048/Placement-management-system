public class Trainer {
    private static int nextId = 1;
    private final int id;
    private String name;
    private String expertise;

    public Trainer(String name, String expertise) {
        this.id = nextId++;
        this.name = name;
        this.expertise = expertise;
    }

    public Trainer(int id, String name, String expertise) {
        this.id = id;
        this.name = name;
        this.expertise = expertise;
        if (id >= nextId) {
            nextId = id + 1;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    @Override
    public String toString() {
        return String.format("Trainer{id=%d, name='%s', expertise='%s'}", id, name, expertise);
    }
}
