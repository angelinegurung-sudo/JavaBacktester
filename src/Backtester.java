import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Backtester {
    public static void main(String[] args) {
        System.out.println("Project commence");

        ArrayList<Double> closingPrices = new ArrayList<>();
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
} catch(Exception e){
    e.printStackTrace();
        }


    for (int i = 2; i < closingPrices.size(); i++) {
        double sma = (closingPrices.get(i) + closingPrices.get(i - 1) + closingPrices.get(i - 2)) / 3.0;
        System.out.println("sma: " + sma );

        if( closingPrices.get(i) > sma) {
            System.out.println("BUY");
        } else {
            System.out.print("SELL");
        }
    }


}
}
