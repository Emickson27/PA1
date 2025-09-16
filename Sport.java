/*  Jesus Munoz
 * 80788954
 * Advance Object Oriented
 * September 4 2025
 */
import java.io.*;
import java.util.*;

public class Sport{

    //Attributes
    private int eventId;
    private String type;
    private String name;
    private String date;
    private String time;
    private double vipPrice;
    private double goldPrice;
    private double silverPrice;
    private double bronzePrice;
    private double generalPrice;

    //Constructor
    public Sport(int eventIdIn, String typeIn, String nameIn, String dateIn, String timeIn,
                 double vipPriceIn, double goldPriceIn, double silverPriceIn,
                 double bronzePriceIn, double generalPriceIn){
        this.eventId = eventIdIn;
        this.type = typeIn;
        this.name = nameIn;
        this.date = dateIn;
        this.time = timeIn;
        this.vipPrice = vipPriceIn;
        this.goldPrice = goldPriceIn;
        this.silverPrice = silverPriceIn;
        this.bronzePrice = bronzePriceIn;
        this.generalPrice = generalPriceIn;
    }

    //Getters & Setters
    public void setEventId(int eventIdIn){
        this.eventId = eventIdIn;
    }
    public int getEventId(){
        return this.eventId;
    }

    public void setTypeIn(String typeIn){
        this.type = typeIn;
    }
    public String getType(){
        return this.type;
    }

    public void setName(String nameIn){
        this.name = nameIn;
    }
    public String getName(){
        return this.name;
    }

    public void setDate(String dateIn){
        this.date = dateIn;
    }
    public String getDate(){
        return this.date;
    }

    public void setTime(String timeIn){
        this.time = timeIn;
    }
    public String getTime(){
        return this.time;
    }

    public void setVipPrice(double vipPriceIn){
        this.vipPrice = vipPriceIn;
    }
    public double getVipPrice(){
        return this.vipPrice;
    }

    public void setGoldPrice(double goldPriceIn){
        this.goldPrice = goldPriceIn;
    }
    public double getGoldPrice(){
        return this.goldPrice;
    }

    public void setSilverPrice(double silverPriceIn){
        this.silverPrice = silverPriceIn;
    }
    public double getSilverPrice(){
        return this.silverPrice;
    }

    public void setBronzePrice(double bronzePriceIn){
        this.bronzePrice = bronzePriceIn;
    }
    public double getBronzePrice(){
        return this.bronzePrice;
    }

    public void setGeneralPrice(double generalPriceIn){
        this.generalPrice = generalPriceIn;
    }
    public double getGeneralPrice(){
        return this.generalPrice;
    }

    //Print method
    public String printInfo(){
        return "Event ID: " + eventId + "\n" +
                "Type: " + type + "\n" +
                "Name: " + name + "\n" +
                "Date: " + date + "\n" +
                "Time: " + time + "\n" +
                "VIP Price: " + vipPrice + "\n" +
                "Gold Price: " + goldPrice + "\n" +
                "Silver Price: " + silverPrice + "\n" +
                "Bronze Price: " + bronzePrice + "\n" +
                "General Price: " + generalPrice;
    }

    //Main (program starts here)
    public static void main(String[] args) {
        List<Sport> sportsListInfo = new ArrayList<>(); //list to hold all the events
        String filePath = "C:\\Adv. Object Programming\\Assignment_0\\EventListPA0(Sheet1).csv"; //My CSV path

        //Read CSV file and load data into objects
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;
            boolean isFirstLine = true; //skip the header row

            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false; //skip column names
                    continue;
                }

                String[] parts = line.trim().split(",");
                if (parts.length < 10) continue; //skip bad rows

                //Pull each value and assign it to vars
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

                //Create new Sport object and add to list
                sportsListInfo.add(new Sport(eventId, type, name, date, time,
                        vipPrice, goldPrice, silverPrice, bronzePrice, generalPrice));
            }
            reader.close();
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading file:");
            e.printStackTrace();
        }

        //Menu stuff starts here
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        //Main loop (runs until user picks Exit)
        while (isRunning) {
            System.out.println("\n-------------------------------------");
            System.out.println("|-------Welcome to TicketMiner!--------|");
            System.out.println("-------------------------------------");
            
            System.out.println("1. View all events");
            System.out.println("2. Search event by ID");
            System.out.println("3. Edit an event");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            int userInput = Integer.parseInt(scanner.nextLine().trim()); //Take user input

            switch (userInput) {
                case 1: //show all events
                    for (Sport event : sportsListInfo) {
                        System.out.println("\n--- Event Info ---");
                        System.out.println(event.printInfo());
                    }
                    break;

                case 2: //search by ID
                    System.out.print("Enter event ID: ");
                    int searchId = Integer.parseInt(scanner.nextLine().trim());
                    boolean found = false;
                    for (Sport event : sportsListInfo) {
                        if (event.getEventId() == searchId) {
                            System.out.println("\n--- Event Found ---");
                            System.out.println(event.printInfo());
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Event not found.");
                    break;

                case 3: //Edit event info
                    System.out.print("Enter event ID to edit: ");
                    int editId = Integer.parseInt(scanner.nextLine().trim());
                    Sport eventToEdit = null;

                    for (Sport event : sportsListInfo) {
                        if (event.getEventId() == editId) {
                            eventToEdit = event;
                            break;
                        }
                    }

                    if (eventToEdit == null) {
                        System.out.println("Event not found.");
                        break;
                    }

                    boolean editing = true;
                    while (editing) {
                        System.out.println("\nEditing Event:");
                        System.out.println(eventToEdit.printInfo());
                        System.out.println("1. Name\n2. Date\n3. Time\n4. VIP Price\n5. Gold Price\n6. Silver Price\n7. Bronze Price\n8. General Price\n9. Save\n10. Cancel");
                        System.out.print("Choice: ");
                        int choice = Integer.parseInt(scanner.nextLine());

                        switch (choice) {
                            case 1 -> { System.out.print("New name: "); eventToEdit.setName(scanner.nextLine().trim()); }
                            case 2 -> { System.out.print("New date: "); eventToEdit.setDate(scanner.nextLine().trim()); }
                            case 3 -> { System.out.print("New time: "); eventToEdit.setTime(scanner.nextLine().trim()); }
                            case 4 -> { System.out.print("New VIP price: "); eventToEdit.setVipPrice(Double.parseDouble(scanner.nextLine().trim())); }
                            case 5 -> { System.out.print("New Gold price: "); eventToEdit.setGoldPrice(Double.parseDouble(scanner.nextLine().trim())); }
                            case 6 -> { System.out.print("New Silver price: "); eventToEdit.setSilverPrice(Double.parseDouble(scanner.nextLine().trim())); }
                            case 7 -> { System.out.print("New Bronze price: "); eventToEdit.setBronzePrice(Double.parseDouble(scanner.nextLine().trim())); }
                            case 8 -> { System.out.print("New General price: "); eventToEdit.setGeneralPrice(Double.parseDouble(scanner.nextLine().trim())); }
                            case 9 -> {
                                //Save back to file
                                try {
                                    BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
                                    writer.write("ID,Type,Name,Date,Time,VIP,Gold,Silver,Bronze,GeneralAdmission\n");
                                    for (Sport event : sportsListInfo) {
                                        writer.write(event.getEventId() + "," + event.getType() + "," + event.getName() + "," +
                                                event.getDate() + "," + event.getTime() + "," +
                                                event.getVipPrice() + "," + event.getGoldPrice() + "," +
                                                event.getSilverPrice() + "," + event.getBronzePrice() + "," +
                                                event.getGeneralPrice() + "\n");
                                    }
                                    writer.close();
                                    System.out.println("Changes saved.");
                                } catch (IOException e) {
                                    System.out.println("Error saving file.");
                                    e.printStackTrace();
                                }
                                editing = false;
                            }
                            case 10 -> { System.out.println("Canceled."); editing = false; }
                            default -> System.out.println("Invalid choice.");
                        }
                    }
                    break;

                case 4: //Exit
                    isRunning = false;
                    break;

                default: //Any other input not valid
                    System.out.println("Invalid option.");
            }
        }
        System.out.println("Thank you for using TicketMiner!");
        scanner.close();
    }
}
