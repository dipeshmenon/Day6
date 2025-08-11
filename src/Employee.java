import java.util.HashSet;

public class Employee {

     String name;
     int id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }


    public boolean equals (Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return id == e.id && name.equals(e.name);
    }


    public int hashCode(){
        return id * 31 + name.hashCode();
    }


    public Employee() {
    }

    public void hashSetExample(){
        HashSet<Employee> employees = new HashSet<>();
        employees.add(new Employee("DIPESH",111));
        employees.add(new Employee("DIPESH",111));
        System.out.println(employees.size());
    }


}
