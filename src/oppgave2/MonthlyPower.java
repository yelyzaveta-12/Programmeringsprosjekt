package oppgave2;

public class MonthlyPower {


        // a) print power usage for a month
        public static void print_PowerUsage(double[][] usage) {

            for(int i = 0; i < usage.length; i++) {
                for(int j = 0; j < usage[0].length; j++) {
                    System.out.print(usage[i][j] + " ");
                }
            }
        }

        // b) print power prices for a month
        public static void print_PowerPrices(double[][] prices) {

            for(int i = 0; i < prices.length; i++) {
                for(int j = 0; j < prices[0].length; j++) {
                    System.out.print(prices[i][j] + " ");
                }
            }
        }

        // c) compute total power usage for a month
        public static double computePowerUsage(double[][] usage) {

            double sum = 0;
            for(int  i = 0; i < usage.length; i++) {
                for(int  j = 0; j < usage[i].length; j++) {
                    sum  += usage[i][j];
                }
            }
            return sum;
        }

        // d) determine whether a given threshold in powerusage for the month has been exceeded
        public static boolean exceedThreshold(double[][] powerusage, double threshold) {

            boolean exceeded = false;
            double usage = 0;

            for(int  i = 0; i < powerusage.length; i++) {
                for (int j = 0; j < powerusage[i].length; j++) {
                    usage += powerusage[i][j];
                }
                if (usage > threshold) {
                    exceeded = true;
                }
            }
            return exceeded;
        }

        // e) compute spot price
        public static double computeSpotPrice(double[][] usage, double[][] prices) {

            double price = 0;
            double totalPrice = 0;
            double totalUsage = 0;

            for(int  i = 0; i < usage.length; i++) {
                for(int  j = 0; j < usage[i].length; j++) {
                    totalPrice += usage[i][j] * prices[i][j];
                    totalUsage += usage[i][j];
                }

                if(totalUsage > 0){
                    price = totalPrice / totalUsage;
                }
            }

            return price;
        }

        // f) power support for the month
        public static double computePowerSupport(double[][] usage, double[][] prices) {

            double support = 0;
            for(int  i = 0; i < usage.length; i++) {
                for(int  j = 0; j < usage[i].length; j++) {
                    double u = usage[i][j];
                    double p = prices[i][j];

                    // ??? support += usage[i][j] * prices[i][j];

                    if (p > 0.9375){
                        support += (p - 0.9375) * u * 0.9;
                    }
                }
            }

            return support;
        }

        // g) Norgesprice for the month
        public static double computeNorgesPrice(double[][] usage) {

            double price = 0;

            for(int  i = 0; i < usage.length; i++) {
                for(int  j = 0; j < usage[i].length; j++) {
                    price += usage[i][j] * (1 / 2);
                }
            }

            return price;
        }
    }

