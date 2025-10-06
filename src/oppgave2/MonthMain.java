package oppgave2;

public class MonthMain {
    public static void main(String[] args) {

    // test data
    double[][] power_prices_month = MonthPowerData.powerprices_month;
    double[][] power_usage_month = MonthPowerData.powerusage_month;

        System.out.println("==============");
        System.out.println("OPPGAVE 2");
        System.out.println("==============");
        System.out.println();

        //a
        MonthlyPower.print_PowerUsage(power_usage_month);
        System.out.println();

        //b
        MonthlyPower.print_PowerPrices(power_prices_month);
        System.out.println();

        //c
        MonthlyPower.computePowerUsage(power_usage_month);
        System.out.println();

        //d
        double threshold = 100;
        MonthlyPower.exceedThreshold(power_usage_month, threshold);
        System.out.println();

        //e  public static double computeSpotPrice(double[][] usage, double[][] prices) {
        MonthlyPower.computeSpotPrice(power_usage_month, power_prices_month);
        System.out.println();

        //f  computePowerSupport(double[][] usage, double[][] prices)
        MonthlyPower.computePowerSupport(power_usage_month, power_prices_month);
        System.out.println();

        //g  Norgesprice for the month
        MonthlyPower.computeNorgesPrice(power_usage_month);
        System.out.println();
}
}

