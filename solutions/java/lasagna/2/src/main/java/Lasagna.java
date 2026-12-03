public class Lasagna {
    private static final int EXPECTED_MINUTES_IN_OVEN = 40;
    private static final int LAYER_PREPARATION_MINUTES = 2;

    public int expectedMinutesInOven() {
        return EXPECTED_MINUTES_IN_OVEN;
    }

    public int remainingMinutesInOven(int actualMinutesInOven) {
        return expectedMinutesInOven()-actualMinutesInOven;
    }

    public int preparationTimeInMinutes(int numberOfAddedLayers) {
        return LAYER_PREPARATION_MINUTES*numberOfAddedLayers;
    }

    public int totalTimeInMinutes(int numberOfAddedLayers, int numberOfMinutesInOven) {
        return preparationTimeInMinutes(numberOfAddedLayers) + numberOfMinutesInOven;
    }
}
