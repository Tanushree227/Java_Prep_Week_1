
abstract class Vehicle
{
    //Abstract Methods: A method declared without the body using the abstract keyword
    abstract void start();
}

class Car
{
    public void start()
    {
        System.out.println("Vroom... Vroom");
    }
}

public class AbstractMethods {
    public static void main(String[] args)
    {
        Car obj = new Car();
        obj.start();
    }
}
