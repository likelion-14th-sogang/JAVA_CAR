import Electronics.Cars.*;

public class Main {
    public static void main(String[] args) {
        ElectricCar ec1=new ElectricCar("KIA",100,20);
        ElectricCar ec2=new ElectricCar("BMW",200,70);
        Car car=new Car("현대");

        car.accelerate();
        System.out.println();

        ec1.accelerate();
        ec1.accelerate();
        System.out.println();

        ec2.accelerate();
        ec2.accelerate();

    }
}