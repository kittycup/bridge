package patterns;

interface Workshop {
    void work();
}

class Produce implements Workshop {
    public void work() {
        System.out.print("Produced");
    }
}

class Assemble implements Workshop {
    public void work() {
        System.out.print(" and Assembled.");
    }
}

abstract class Vehicle {
    protected Workshop w1;
    protected Workshop w2;

    protected Vehicle(Workshop w1, Workshop w2) {
        this.w1 = w1;
        this.w2 = w2;
    }

    abstract void manufacture();
}

class Car extends Vehicle {
    public Car(Workshop w1, Workshop w2) {
        super(w1, w2);
    }

    public void manufacture() {
        System.out.print("Car ");
        w1.work();
        w2.work();
        System.out.println();
    }
}

class Bike extends Vehicle {
    public Bike(Workshop w1, Workshop w2) {
        super(w1, w2);
    }

    public void manufacture() {
        System.out.print("Bike ");
        w1.work();
        w2.work();
        System.out.println();
    }
}

public class BridgePattern {
    public static void main(String[] args) {
        Vehicle car = new Car(new Produce(), new Assemble());
        car.manufacture();

        Vehicle bike = new Bike(new Produce(), new Assemble());
        bike.manufacture();
    }
}
