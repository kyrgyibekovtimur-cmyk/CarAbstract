public class Toyota extends Car {
    public Toyota(String model, String colour, int maxSpeed) {
        super(model, colour, maxSpeed);
    }

    @Override
    public void gas() {
        System.out.println("ride");
    }

    @Override
    public void brake() {
        System.out.println("brake");
    }

    @Override
    public String toString() {
        return "Toyota " + super.toString();
    }
}


