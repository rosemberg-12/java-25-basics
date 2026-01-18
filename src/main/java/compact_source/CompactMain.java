
String EXIT_COMMAND= "exit";

void main() {

    List<Employee> employees= new ArrayList<>();

    while(true){
        IO.println("Insert the first name");
        var firstName= IO.readln().trim();
        if(EXIT_COMMAND.equalsIgnoreCase(firstName)){
            break;
        }
        IO.println("Insert the last name");
        var lastName= IO.readln().trim();

        var e= new Employee(firstName, lastName);
        employees.add(e);
        IO.println("Employee registered");
    }

    IO.println("Printing employees");
    employees.forEach(IO::println);

}

record Employee(String firstName,String lastName){

    @Override
    public String toString() {
        return String.format("%s %s", this.firstName, this.lastName);
    }
}
