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

        // a)
        System.out.println("Power usage per month:");
        MonthlyPower.print_PowerUsage(power_usage_month);
        System.out.println();

        // b)
        System.out.println("Power prices per month:");
        MonthlyPower.print_PowerPrices(power_prices_month);
        System.out.println();

        // c)
        double totalUsage = MonthlyPower.computePowerUsage(power_usage_month);
        System.out.println("Total power usage: " + totalUsage);
        System.out.println();

        // d)
        double threshold = 100;
        boolean exceeded = MonthlyPower.exceedThreshold(power_usage_month, threshold);
        System.out.println("Threshold of " + threshold + " exceeded? " + exceeded);
        System.out.println();

        // e)
        double spotPrice = MonthlyPower.computeSpotPrice(power_usage_month, power_prices_month);
        System.out.println("Compute Spot Price: " + spotPrice);
        System.out.println();

        // f)
        double powerSupport = MonthlyPower.computePowerSupport(power_usage_month, power_prices_month);
        System.out.println("Compute Power Support: " + powerSupport);
        System.out.println();

        // g)
        double norgesPrice = MonthlyPower.computeNorgesPrice(power_usage_month);
        System.out.println("Compute Norges Price: " + norgesPrice);
        System.out.println();
    }
}

