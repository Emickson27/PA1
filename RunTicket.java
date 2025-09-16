import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class RunTicket {

    public static void main(String[] args){
        ArrayList<Event> events = new ArrayList<>();

        String fileName = "C:\\Adv. Object Programming\\Assignment_0\\EventListPA1(Sheet1).csv";

        try(BufferedReader br = new BufferedReader(new FileReader(fileName))){
            String line;
            br.readLine(); //skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(","); // comma splits

                int eventId = (int) Double.parseDouble(parts[0].trim());
                String type = parts[1].trim();
                String name = parts[2].trim();
                String date = parts[3].trim();
                String time = parts[4].trim();

                double vipPrice = Double.parseDouble(parts[5].trim());
                double goldPrice = Double.parseDouble(parts[6].trim());
                double silverPrice = Double.parseDouble(parts[7].trim());
                double bronzePrice = Double.parseDouble(parts[8].trim());
                double generalPrice = Double.parseDouble(parts[9].trim());

                 String venueName = parts[10].trim();
                 int pctSeatsUnavailable = (int) Double.parseDouble(parts[11].trim());


                // Create a ticketPrices map
                java.util.Map<String, Double> prices = new java.util.HashMap<>();
                prices.put("VIP", vipPrice);
                prices.put("Gold", goldPrice);
                prices.put("Silver", silverPrice);
                prices.put("Bronze", bronzePrice);
                prices.put("General", generalPrice);






            }
        }
    }
}
