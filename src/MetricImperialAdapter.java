//Adapter

public class MetricImperialAdapter implements UnitConverter {
//    Enum for directions
    public enum Direction { METERS_TO_FEET, FEET_TO_METERS }

    private final ImperialConverter converter;
    private final Direction direction;

//    constructor
    public MetricImperialAdapter(ImperialConverter converter, Direction direction) {
        this.converter = converter;
        this.direction = direction;
    }

//    overridden method from UnitConverter(target)
    @Override
    public double convert(double value) {
        if (direction == Direction.METERS_TO_FEET) {
            return converter.metersToFeet(value);
        } else { // FEET_TO_METERS
            return converter.feetToMeters(value);
        }
    }
}

