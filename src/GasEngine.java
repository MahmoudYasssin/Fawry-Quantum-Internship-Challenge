public class GasEngine implements Engine {

    @Override
    public void start() {
        System.out.println("Gas engine started");
    }

    @Override
    public void stop() {
        System.out.println("Gas engine stopped");
    }

    @Override
    public void increaseSpeed(int speed) {
        System.out.println("Gas engine increasing speed "+speed);
    }

    @Override
    public void decreaseSpeed(int speed) {
        System.out.println("Gas engine decreasing speed "+speed);
    }
}