package ie.atu.oopsem2week2;

public class Calculator {
    //Declaring variables
    private float total;
    private String operation;

    public Calculator(float total, String operation) {
        //Constructors
        this.total = total;
        this.operation = operation;
    }

    public Calculator() {
        //Constructors
        this.total = 0;
        this.operation = "";
    }

    //Setters and getters

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }
}
