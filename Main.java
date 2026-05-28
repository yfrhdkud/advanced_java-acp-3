interface Vehicle{
    public void changeGear(int a);
    public void speedUp(int a);
    public void applyBrakes(int a);
}

class Car implements Vehicle{
    int speed;
    int gear;

    @Override
    public void changeGear(int newGear){
        gear = newGear;
    }

    @Override
    public void speedUp(int increment){
        speed += increment;
    }

    @Override
    public void applyBrakes(int decrement){
        speed = speed - decrement;
    }

    public void printStates(){
        System.out.println("Speed: " + speed + " gear: " + gear);
    }
}

class Bus implements Vehicle{
    int speed;
    int gear;

    @Override
    public void changeGear(int newGear){
        gear = newGear;
    }

    @Override
    public void speedUp(int increment){
        speed += increment;
    }

    @Override
    public void applyBrakes(int decrement){
        speed = speed - decrement;
    }

    public void printStates(){
        System.out.println("Speed: " + speed + " gear: " + gear);
    }
}

class Tank implements Vehicle{
    int speed;
    int gear;

    @Override
    public void changeGear(int newGear){
        gear = newGear;
    }

    @Override
    public void speedUp(int increment){
        speed += increment;
    }

    @Override
    public void applyBrakes(int decrement){
        speed = speed - decrement;
    }

    public void printStates(){
        System.out.println("Speed: " + speed + " gear: " + gear);
    }
}

public class main{
    public static void main(String[] args){

        Car car = new Car();
        car.changeGear(10);
        car.speedUp(15);
        car.applyBrakes(8);

        System.out.println("Car present state");
        car.printStates();

       Bus bus = new Bus();
        bus.changeGear(9);
        bus.speedUp(42);
        bus.applyBrakes(19);

        System.out.println("Bus present state");
        bus.printStates();

        Tank tank = new Tank();
        tank.changeGear(20072);
        tank.speedUp(2145246);
        tank.applyBrakes(24362);

        System.out.println("Tank present state");
        tank.printStates();
    }
}