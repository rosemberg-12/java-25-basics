void main() {
    // Switch Expression with pattern machine
    List<String> commands= List.of("one", "two");

    int number= switch (commands){
        case ArrayList<String> al -> 3;
        case LinkedList<String> ll-> 4;
        default -> 0;
    };

    IO.println(number);

    // Switch expression with comparison
    Object value= "test";
    int number2= switch (value.toString()){
        case "test" -> 3;
        case "test2" -> 4;
        default -> 0;
    };

    IO.println(number2);

}