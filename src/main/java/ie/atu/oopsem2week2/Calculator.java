package ie.atu.oopsem2week2;

public class Calculator {
    private float total;
    private String operation;

    public Calculator(float total, String operation) {
        this.total = total;
        this.operation = operation;
    }

    public Calculator() {
        this.total = 0;
        this.operation = "";
    }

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
