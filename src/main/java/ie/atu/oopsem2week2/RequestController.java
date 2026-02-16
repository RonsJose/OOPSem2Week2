package ie.atu.oopsem2week2;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class RequestController {
    @GetMapping("/hello") //Endpoint
    public String hello()
    {
        return "Hello World";
    }

    @GetMapping("/greet/{name}")//Endpoint
    public String greetByName(@PathVariable String name)
    {
        return "Hello " + name + "!";
    } // Using path variable

    @GetMapping("/details")//Endpoint
    public String details(@RequestParam String name,@RequestParam int age){
        return "Name:" + name +", Age: " + age;
    } //Using request parameters

    @GetMapping("/person")//Endpoint
    public Person getPerson(){
         Person person= new Person(19,"rons"); // Making a new instance of person
         return person;
    }

    @GetMapping("/calculator")//Endpoint
    public Calculator calculate(@RequestParam float num1, @RequestParam float num2, @RequestParam String operation) //Using request parameters
    {
        //Variables
        float result =0;
        String operationType = operation.toLowerCase();

        if(operationType.equals("divide")&&num2==0){ // Checks for divide by 0 error
            return new Calculator(0, "Can't divide by zero");
        }
        switch (operationType) //Checks operation and does the math
        {
            case "add":
                result = num1 + num2;
                break;
            case "subtract":
                result = num1 - num2;
                break;
            case "multiply":
                result = num1 * num2;
                break;
            case "divide":
                result = num1 / num2;
                break;
            default:
                return new Calculator(0, "Not an operator");
        }
        return new Calculator(result,operationType); //Returns answer and operation
    }
}

