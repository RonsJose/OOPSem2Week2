package ie.atu.oopsem2week2;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class RequestController {
    @GetMapping("/hello")
    public String hello()
    {
        return "Hello World";
    }

    @GetMapping("/greet/{name}")
    public String greetByName(@PathVariable String name)
    {
        return "Hello " + name + "!";
    }

    @GetMapping("/details")
    public String details(@RequestParam String name,@RequestParam int age){
        return "Name:" + name +", Age: " + age;
    }

    @GetMapping("/person")
    public Person getPerson(){
         Person person= new Person(19,"rons");
         return person;
    }

    @GetMapping("/calculator")
    public Calculator calculate(@RequestParam float num1, @RequestParam float num2, @RequestParam String operation)
    {
        float result =0;
        String operationType = operation.toLowerCase();

        if(operationType.equals("divide")&&num2==0){
            return new Calculator(0, "Can't divide by zero");
        }
        switch (operationType)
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
        return new Calculator(result,operationType);
    }
}

