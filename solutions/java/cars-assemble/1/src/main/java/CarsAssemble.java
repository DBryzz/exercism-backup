public class CarsAssemble {
    public static int DEFAULT_PRODUTION_PER_HOUR = 221;

    public double productionRatePerHour(int speed) {
        if (speed >= 10) {
            return (speed*DEFAULT_PRODUTION_PER_HOUR) * 77.0/100;
        }
        if (speed == 9) {
            return (speed*DEFAULT_PRODUTION_PER_HOUR) * 80.0/100;
        }
        if (speed >= 5 && speed<=8) {
            return (speed*DEFAULT_PRODUTION_PER_HOUR) * 90.0/100;
        } else
            return (speed*DEFAULT_PRODUTION_PER_HOUR) * 100/100;
    }

    public int workingItemsPerMinute(int speed) {
            return (int) productionRatePerHour(speed)/60;
    }
}
