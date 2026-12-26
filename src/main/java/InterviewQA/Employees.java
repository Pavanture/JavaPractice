package InterviewQA;

public class Employees {
    int Id;
    String Name;
    Long Salary;

    public Employees(int id, String name, Long salary) {
        Id = id;
        Name = name;
        Salary = salary;
    }

    @Override
    public String toString() {
        return "Employees{" +
                "Id=" + Id +
                ", Name='" + Name + '\'' +
                ", Salary=" + Salary +
                '}';
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Long getSalary() {
        return Salary;
    }

    public void setSalary(Long salary) {
        Salary = salary;
    }
}
