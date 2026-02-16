package ie.atu.oopsem2week2;

public class Person {
    //Declaring variables
    private String name;
    private Integer age;

    //Constructors
    public Person(Integer age, String name) {
        this.age = age;
        this.name = name;
    }
    public Person() {
        this.age = 0;
        this.name = "";
    }

    ///Setters and getters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
