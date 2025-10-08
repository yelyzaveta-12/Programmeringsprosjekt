package oppgave2;

public class MonthlyPower {


        // a) print power usage for a month
        public static void print_PowerUsage(double[][] usage) {

            for(int i = 0; i < usage.length; i++) {
                for(int j = 0; j < usage[0].length; j++) {
                    System.out.print(usage[i][j]);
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

            double usage = 0;

            for(int  i = 0; i < powerusage.length; i++) {
                for (int j = 0; j < powerusage[i].length; j++) {
                    usage += powerusage[i][j];
                    if (usage > threshold) {
                        return true;
                    }
                }
            }
            return false;
        }

        // e) compute spot price
        public static double computeSpotPrice(double[][] usage, double[][] prices) {

            double total = 0;

            for(int  i = 0; i < usage.length; i++) {
                for (int j = 0; j < usage[i].length; j++) {
                    total += usage[i][j] * prices[i][j];

                }
            }
            return total;
        }

        // f) compute power support for the month
        public static double computePowerSupport(double[][] usage, double[][] prices) {

            double support = 0;

            for(int  i = 0; i < usage.length; i++) {
                for(int  j = 0; j < usage[i].length; j++) {
                    double u = usage[i][j];
                    double p = prices[i][j];

                    // ??? support += usage[i][j] * prices[i][j];

                    if (p > 0.9375){
                        support += (p - 0.9375) * u * 0.9; //same formula as oppagave1
                    }
                }
            }

            return support;
        }



        // g) Norgesprice for the month
        public static double computeNorgesPrice(double[][] usage) {

            double totalUsage = 0;

            //Utvidet for-løkke
            for(double[] day : usage) {
                for(double hour : day) {
                    totalUsage += hour;
                }
            }

            //Rate of Norgespris is 0.5 nok/kWh
            double Norgespris = 0.5;
            return totalUsage * Norgespris;

        }
    }

