package oppgave1;

public class DailyPower {


    // a) print power prices during a day
    public static void printPowerPrices(double[] prices) {
        for(int i = 0; i < prices.length; i++) {
            System.out.printf("%.2f NOK ", prices[i]);
        }


        //try extrended loop as in the forelesning 
        //for(double price : prices) {
        //    System.out.printf(prices + " NOK ");
        // }
        // System.out.println();
    }


    // b) print power usage during a day
    public static void printPowerUsage(double[] usage) {
        for(int i = 0; i < usage.length; i++) {
            System.out.printf("%.2f kWh", usage[i]);
        }
        System.out.println();
    }


    // c) compute power usage for a single day
    public static double computePowerUsage(double[] usage) {

        double sum = 0;
        //for-løkke
        for(int i = 0; i < usage.length; i++) {
            sum += usage[i];
        }

        //extended loop
        for(double u : usage) {
            sum += u;
        }
        return sum;
    }


    // d) compute spot price for a single day
    // Strømpris med spotpris
    public static double computeSpotPrice(double[] usage, double[] prices) {

        if (usage == null || prices == null) {
            throw new IllegalArgumentException();
        }
        if (usage.length != prices.length) {
            throw new IllegalArgumentException();
        }
        double totalpriceusage = 0;
        for(int i = 0; i < prices.length; i++) {
            totalpriceusage += usage[i] * prices[i];
        }
        return totalpriceusage;
    }


    // e) compute power support for a given usage and price
    private static final double THRESHOLD = 0.9375; //93.75 øre
    private static final double PERCENTAGE = 0.9; //90%

    private static double getSupport(double usage, double price) {

        double support = 0;
        //support = (price - threshold) * usage * 0.9

        if (price > THRESHOLD) {
            support = (price - THRESHOLD) * usage * PERCENTAGE;
        }

        return support;
    }


    // f) compute power support(strømstøtte) for a single day
    public static double computePowerSupport(double[] usage, double[] prices) {

        double powersupport = 0;
        for(int i = 0; i < usage.length; i++) {
            powersupport += getSupport(usage[i], prices[i]);
        }

        return powersupport;
    }



    private static final double NORGESPRIS_KWH = 0.5; //o,50 nok/kWh

    // g) compute norges pris (peak usage) for a single day
    // aka norgepris = fastpris 0.50 nok/kWh
    public static double computeNorgesPrice(double[] usage) {

        double price = 0;
        for (int i = 0; i < usage.length; i++) {
            price += usage[i] * NORGESPRIS_KWH;
        }
        return price;
    }


    // h) compute peak usage during a single day
    // Finn størst strømforbruk per time
    public static double findPeakUsage(double[] usage) {
        //looking for max number from the table of power usage

        double max = 0;
        for(int i = 0; i < usage.length; i++) {
            if(usage[i] > max) { // if the larger number is found
                max = usage[i]; // update max, Liz
            }
        }
        return max;
    }

    
    // i) compute average power usage during a day
    public static double findAvgPower(double[] usage) {

        double average = 0; // sum of all usage / time
        double sum = computePowerUsage(usage); //cause this method summed up all usage values

        return  average = sum / usage.length;
    }
}

