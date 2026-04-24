public class Car {
    private Engine engine;
    private int speed = 0;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        engine.start();
        speed = 0;
    }

    public void stop() {
        if (speed == 0) {
            engine.stop();
        } else {
            System.out.println("Stop the car first!");
        }
    }

    public void accelerate() {
        if (speed < 200) {
            speed += 20;
            engine.increaseSpeed(speed);
           // System.out.println("Car speed: " + speed);
        }
    }

    public void brake() {
        if (speed > 0) {
            speed -= 20;
            engine.decreaseSpeed(speed);
           // System.out.println("Car speed: " + speed);
        }
        else {
            engine.stop();
        }

    }

    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Engine replaced");
    }
}