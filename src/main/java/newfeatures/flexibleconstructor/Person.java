package newfeatures.flexibleconstructor;

public abstract class Person {

    final private String name;
    final private String lastName;

    public Person(String name, String lastName){
        this.name=name;
        this.lastName=lastName;
    }

    @Override
    public String toString() {
        return this.name + " - "+ this.lastName;
    }
}
