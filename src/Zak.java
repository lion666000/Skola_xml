import java.util.ArrayList;

public class Zak {
    private String name;
    private String className;
    private ArrayList<Predmet> subjects;

    public Zak(String name, String className, ArrayList<Predmet> subjects) {
        this.name = name;
        this.className = className;
        this.subjects = subjects;
    }

    public String getName() {
        return name;
    }

    public String getClassName() {
        return className;
    }

    public ArrayList<Predmet> getSubjects() {
        return subjects;
    }

    @Override
    public String toString() {
        return "Zak{" +
                "name='" + name + '\'' +
                ", className='" + className + '\'' +
                ", subjects=" + subjects +
                '}';
    }
}
