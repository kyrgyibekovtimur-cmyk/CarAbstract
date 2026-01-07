public class Lamborgini extends Car{


    public Lamborgini(String model, String colour, int maxSpeed) {
        super(model, colour, maxSpeed);
    }

    @Override
    public void gas() {
        System.out.println("fast");
    }

    @Override
    public void brake() {
        System.out.println("brake");
    }

    @Override
    public String toString() {
        return "Lamborgini " + super.toString();
    }
}
