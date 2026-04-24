public class CarFactory {
    public static Car createCar(String type) {
        Engine engine;

        switch (type.toLowerCase()) {
            case "gas":
                engine = new GasEngine();
                break;
            case "electric":
                engine = new ElectricEngine();
                break;
            case "hybrid":
                engine = new HybridEngine(new GasEngine(),new ElectricEngine());
                break;
            default:
                throw new IllegalArgumentException("Invalid engine type");
        }

        return new Car(engine);
    }
}