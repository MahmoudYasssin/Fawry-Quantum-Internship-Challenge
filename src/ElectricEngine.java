public class ElectricEngine implements Engine {

    @Override
    public void start() {
        System.out.println("Electric engine started");
    }

    @Override
    public void stop() {
        System.out.println("Electric engine stopped");
    }

    @Override
    public void increaseSpeed(int speed) {
        System.out.println("Electric engine increasing speed "+speed);
    }

    @Override
    public void decreaseSpeed(int speed) {
        System.out.println("Electric engine decreasing speed "+speed);
    }
}