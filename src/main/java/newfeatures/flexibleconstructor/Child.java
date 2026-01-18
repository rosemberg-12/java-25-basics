package newfeatures.flexibleconstructor;

public class Child extends Person{

    private final int age;

    public Child(String name, String lastName, int age){
        if (age <18){
            throw new RuntimeException("The age needs to be 18 or higher");
        }
        this.age=age;
        super(name, lastName);
    }

    @Override
    public String toString() {
        return super.toString() + " - " + this.age;
    }
}
