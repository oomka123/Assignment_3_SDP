//Client

public class Main {
    public static void main(String[] args) {

//        Adaptee class
        ImperialConverter imperialConverter = new ImperialConverter();

//        Adapter classes
        UnitConverter converterToFeet = new MetricImperialAdapter(imperialConverter, MetricImperialAdapter.Direction.METERS_TO_FEET);
        UnitConverter converterToMeters = new MetricImperialAdapter(imperialConverter, MetricImperialAdapter.Direction.FEET_TO_METERS);

        double meters1 = 10;
        double feet1 = converterToFeet.convert(meters1);

        System.out.println(meters1 + " meters = " + feet1 + " feet");


        double feet2 = 100;
        double meters2 = converterToMeters.convert(feet2);

        System.out.println(feet2 + " feet = " + meters2 + " meters");

    }
}