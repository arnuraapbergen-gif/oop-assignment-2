import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

interface Payable {
    double getPaymentAmount();
}

abstract class Person implements Payable, Comparable<Person> {
    private static int counter = 1;
    private int id;
    private String name;
    private String surname;

    Person() {
        this.id = counter;
        counter++;
    }

    Person(String name, String surname) {
        this.id = counter;
        counter++;
        this.name = name;
        this.surname = surname;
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

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public abstract String getPosition();

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }
}

class Employee extends Person {
    private String position;
    private double salary;

    Employee() {
        super();
    }

    Employee(String name, String surname, String position, double salary) {
        super(name, surname);
        this.position = position;
        this.salary = salary;
    }

    @Override
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public double getPaymentAmount() {
        return salary;
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(getPaymentAmount(), other.getPaymentAmount());
    }

    @Override
    public String toString() {
        return "Employee: " + super.toString();
    }
}

class Student extends Person {
    private double gpa;

    Student() {
        super();
    }

    Student(String name, String surname, double gpa) {
        super(name, surname);
        this.gpa = gpa;
    }

    @Override
    public String getPosition() {
        return "Student";
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public double getPaymentAmount() {
        if (gpa > 2.67) {
            return 36660.0;
        } else {
            return 0.0;
        }
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(getPaymentAmount(), other.getPaymentAmount());
    }

    @Override
    public String toString() {
        return "Student: " + super.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Employee("John", "Lennon", "Manager", 27045.78));
        people.add(new Employee("George", "Harrison", "Boss", 50000));
        people.add(new Student("Ringo", "Starr", 2.5));
        people.add(new Student("Paul", "McCartney", 3.5));

        Collections.sort(people);
        printData(people);
    }

    static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", p, p.getPaymentAmount());
        }
    }
}
