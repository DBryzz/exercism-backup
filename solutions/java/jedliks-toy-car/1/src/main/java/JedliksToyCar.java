public class JedliksToyCar {
    private int distanceCovered=0;
    private int batteryLife=100;

    public static JedliksToyCar buy() {
        JedliksToyCar newCar = new JedliksToyCar();
        return newCar;
    }

    public String distanceDisplay() {
        return "Driven "+ distanceCovered + " meters";
    }

    public String batteryDisplay() {
        if (batteryLife <= 0) {
            return "Battery empty";
        }
        return "Battery at " + batteryLife + "%";
    }

    public void drive() {
        if (batteryLife == 0) {
            return;
        }

        distanceCovered = distanceCovered + 20;
        batteryLife = batteryLife - 1;
    }
}
