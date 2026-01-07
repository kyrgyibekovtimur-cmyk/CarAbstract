public class Main {
    public static void main(String[] args) {
        Car car = new Toyota("caldini","white",240);
        car.gas();
        car.brake();
        System.out.println(car);
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        Car car1 = new Toyota("camry","black",200);
        System.out.println(car1);
        car1.gas();
        car1.brake();
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        Car car2 = new Lamborgini("fenomeno","orange",360);
        System.out.println(car2);
        car2.gas();
        car2.brake();
        }
    }
