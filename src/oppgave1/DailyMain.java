package oppgave1;

public class DailyMain {

    public static void main(String[] args) {

        // test data
        double[] powerusage_day = DayPowerData.powerusage_day;

        double[] powerprices_day = DayPowerData.powerprices_day;

        System.out.println("==============");
        System.out.println("OPPGAVE 1");
        System.out.println("==============");
        System.out.println();

        // a) print prices
        System.out.println("Power prices during the day: ");
        DailyPower.printPowerPrices(powerprices_day);
        System.out.println();

        // b) print usage
        System.out.println("Power usage during the day:"); // can be but not relevant
        DailyPower.printPowerUsage(powerusage_day); //has to be
        System.out.println();

        // c) total usage
        double totalUsage = DailyPower.computePowerUsage(powerusage_day);
        System.out.println();

        // d) spot price
        double spotPrice = DailyPower.computeSpotPrice(powerusage_day, powerprices_day);
        System.out.println("Spot price (weighted average): " + spotPrice);
        System.out.println();

        // f) total power support
        double totalSupport = DailyPower.computePowerSupport(powerusage_day, powerprices_day);
        System.out.println("Total daily power support: " + totalSupport + " kr");
        System.out.println();

        // g) Norgespris
        double norgesPrice = DailyPower.computeNorgesPrice(powerusage_day);
        System.out.println("Norgespris (0.5 kr/kWh): " + norgesPrice + " kr");
        System.out.println();

        // h) peak usage
        double peak = DailyPower.findPeakUsage(powerusage_day);
        System.out.println("Peak usage in one hour: " + peak + " kWh");
        System.out.println();

        // i) average usage
        double average = DailyPower.findAvgPower(powerusage_day);
        System.out.println("Average hourly usage: " + average + " kWh");
    }
}





