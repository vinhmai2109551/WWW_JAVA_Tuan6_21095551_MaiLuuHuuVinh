package autowiring;

public class Department {
    private String id;
    private String name;
    private Faculty faculty;

    public Department() {
    }

    public Department(Faculty faculty) {
        this.faculty = faculty;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    @Override
    public String toString() {
        return "Department [id=" + id + ", name=" + name + ", faculty=" + faculty + "]";
    }
}
