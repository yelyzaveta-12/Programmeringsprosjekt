package oppgave1;

public class DailyPower {


    // a) print power prices during a day
    public static void printPowerPrices(double[] prices) {
        for(int i = 0; i < prices.length; i++) {
            System.out.print(prices[i] + " ");
        }


        //try extrended loop as in the forelesning 
        for(double price : prices) {
            System.out.print(price + " NOK ");
        }
    }


    // b) print power usage during a day
    public static void printPowerUsage(double[] usage) {
        for(int i = 0; i < usage.length; i++) {
            System.out.print(usage[i] + " ");
        }
    }


    // c) compute power usage for a single day
    public static double computePowerUsage(double[] usage) {

        double sum = 0;
        for(double u : usage) {
            sum += u;
        }
        return sum;
    }


    // d) compute spot price for a single day
    public static double computeSpotPrice(double[] usage, double[] prices) {

        double price = 0;
        double totalPrice = 0;
        double totalUsage = 0;

        for(int i = 0; i < usage.length; i++) {
            totalPrice += usage[i] * prices[i];
            totalUsage += usage[i];
        }
        if(totalUsage > 0){
            price = totalPrice / totalUsage;
        }
        return price;
    }


    // e) compute power support for a given usage and price
    private static final double THRESHOLD = 0.9375;
    private static final double PERCENTAGE = 0.9;

    private static double getSupport(double usage, double price) {

        double support = 0;
        //support = (price - threshold) * usage * 0.9

        if (price > THRESHOLD) {
            support = (price - THRESHOLD) * usage * PERCENTAGE;
        }

        return support;
    }


    // f) compute power support for a single day
    public static double computePowerSupport(double[] usage, double[] prices) {

        double support = 0;
        for(int i = 0; i < usage.length; i++) {
            support += getSupport(usage[i], prices[i]);
        }

        return support;
    }

    private static final double NORGESPRIS_KWH = 0.5;


    // g) compute norges pris (peak usage) for a single day
    public static double computeNorgesPrice(double[] usage) {

        double price = 0;

        for (int i = 0; i < usage.length; i++) {
            price += usage[i] * NORGESPRIS_KWH;
        }
        return price;
    }


    // h) compute peak usage during a single day
    public static double findPeakUsage(double[] usage) {

        double temp_max = 0;

        for(int i = 0; i < usage.length; i++) {
            if(usage[i] > temp_max) {
                temp_max = usage[i];
            }
        }

        return temp_max;
    }

    
    // i) compute average power usage during a day
    public static double findAvgPower(double[] usage) {

        double average = 0;
        double sum = 0;
        for(int i = 0; i < usage.length; i++) {
            sum += usage[i];
        }
        if(usage.length > 0) {
            average = sum / usage.length;
        }

        return average;
    }
}

