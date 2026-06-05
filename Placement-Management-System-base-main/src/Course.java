import java.util.ArrayList;
import java.util.List;

public class Course {
    private static int nextId = 1;
    private final int id;
    private String title;
    private Trainer trainer;
    private int capacity;
    private final List<Student> students = new ArrayList<>();

    public Course(String title, Trainer trainer, int capacity) {
        this.id = nextId++;
        this.title = title;
        this.trainer = trainer;
        this.capacity = capacity;
    }

    public Course(int id, String title, Trainer trainer, int capacity) {
        this.id = id;
        this.title = title;
        this.trainer = trainer;
        this.capacity = capacity;
        if (id >= nextId) {
            nextId = id + 1;
        }
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<Student> getStudents() {
        return students;
    }

    public boolean enrollStudent(Student s) {
        if (students.size() >= capacity) return false;
        if (students.contains(s)) return false;
        students.add(s);
        return true;
    }

    public boolean removeStudent(Student s) {
        return students.remove(s);
    }

    @Override
    public String toString() {
        return String.format("Course{id=%d, title='%s', trainer=%s, capacity=%d, enrolled=%d}", id, title, trainer.getName(), capacity, students.size());
    }
}
