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
        double close = Double.parseDouble(values[4]);
        closingPrices.add(close);



    }
} catch(Exception e){
    e.printStackTrace();
        }
    }
}
