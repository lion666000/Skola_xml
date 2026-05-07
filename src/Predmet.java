public class Predmet {
    private String name;
    private int grade;

    public Predmet(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return "Predmet{" +
                "name='" + name + '\'' +
                ", grade=" + grade +
                '}';
    }
}
