import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Backtester {
    public static void main(String[] args) {
        System.out.println("Project commence");

        ArrayList<Double> closingPrices = new ArrayList<>();
        double cashBalance = 1000000.0;
        int sharePosition = 0;
        int windowSize = 20;
        double startingCash = 1000000.0;

        try {
            FileReader file = new FileReader("stock_data.csv");
            BufferedReader bufferedReader = new BufferedReader(file);
            String line = "";
            bufferedReader.readLine();

            while ((line = bufferedReader.readLine()) != null) {
                String[] values = line.split(",");

                if (values.length <= 4) {
                    continue; // skips empty or broken rows
                }
                double close = Double.parseDouble(values[4]);
                closingPrices.add(close);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        for (int i = windowSize - 1; i < closingPrices.size(); i++) {
            double sum =0.0;
            for (int j = i - windowSize + 1; j <= i; j++) {
                sum += closingPrices.get(j);
            }
            double sma = sum / windowSize;
            System.out.println("sma: " + sma);
            if (closingPrices.get(i) > sma) {
                if (sharePosition == 0 ) {
                    sharePosition = (int) (cashBalance / closingPrices.get(i));
                    cashBalance = cashBalance - (sharePosition * closingPrices.get(i));
                    System.out.println("BUY " + sharePosition + " shares at " + closingPrices.get(i));
                }
            } else {
                if (sharePosition > 0) {
                    cashBalance = cashBalance + ( sharePosition * closingPrices.get(i) );
                    System.out.println("SELL all the shares. New Cash Balance at " + cashBalance);
                    sharePosition = 0;
                }
            }

        }

        double finalStockValue = sharePosition * closingPrices.get(closingPrices.size() - 1);
        double firstPrice = closingPrices.get(0);
        int shares = (int) (startingCash / firstPrice);
        double lastPrice = closingPrices.get(closingPrices.size() - 1);
        double totalPortfolioValue = cashBalance + finalStockValue;
        double holdValue = shares * lastPrice;
        System.out.println("=== FINAL BACKTEST RESULTS ===");
        System.out.println("Ending Cash: " + cashBalance);
        System.out.println("Ending Stock Value: " + finalStockValue);
        System.out.println("Total Portfolio Value: " + totalPortfolioValue);
        System.out.println("Buy and Hold return %: " + (holdValue - startingCash)/startingCash * 100);
        System.out.println("hold value: " + holdValue);
    }
}
