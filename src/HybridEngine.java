public class HybridEngine implements Engine {
    private GasEngine gasEngine ;
    private ElectricEngine electricEngine ;

    public HybridEngine(GasEngine gasEngine, ElectricEngine electricEngine) {
        this.gasEngine = gasEngine;
        this.electricEngine = electricEngine;
    }

    @Override
    public void start() {
        System.out.println("Hybrid engine started");
    }

    @Override
    public void stop() {
        System.out.println("Hybrid engine stopped");
    }

    @Override
    public void increaseSpeed(int speed) {
        if (speed < 50) {
            electricEngine.increaseSpeed(speed);
        } else {
            gasEngine.increaseSpeed(speed);
        }
    }

    @Override
    public void decreaseSpeed(int speed) {
        if (speed < 50) {
            electricEngine.decreaseSpeed(speed);
        } else {
            gasEngine.decreaseSpeed(speed);
        }
    }
}