package in.hb.stock;

import java.io.*;
import java.util.*;


class Stock {
    String symbol;
    double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    public void updatePrice() {
        double change = (Math.random() - 0.5) * 10;
        price += change;
        if (price < 1) price = 1;
    }

    public String toString() {
        return symbol + " : ₹" + String.format("%.2f", price);
    }
}


class Transaction {
    String type;
    String stockSymbol;
    int quantity;
    double price;

    public Transaction(String type, String stockSymbol, int quantity, double price) {
        this.type = type;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
    }

    public String toString() {
        return type + " " + quantity + " " + stockSymbol + " @ ₹" + price;
    }
}


class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    List<Transaction> transactions = new ArrayList<>();

    public void buyStock(Stock stock, int quantity) {
        holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + quantity);
        transactions.add(new Transaction("BUY", stock.symbol, quantity, stock.price));
        System.out.println("Bought successfully!");
    }

    public void sellStock(Stock stock, int quantity) {
        if (!holdings.containsKey(stock.symbol) || holdings.get(stock.symbol) < quantity) {
            System.out.println("Not enough stock to sell!");
            return;
        }
        holdings.put(stock.symbol, holdings.get(stock.symbol) - quantity);
        transactions.add(new Transaction("SELL", stock.symbol, quantity, stock.price));
        System.out.println("Sold successfully!");
    }

    public void showPortfolio(Map<String, Stock> market) {
        double totalValue = 0;
        System.out.println("\n--- Portfolio ---");
        for (String symbol : holdings.keySet()) {
            int qty = holdings.get(symbol);
            double price = market.get(symbol).price;
            double value = qty * price;
            totalValue += value;
            System.out.println(symbol + " | Qty: " + qty + " | Value: ₹" + value);
        }
        System.out.println("Total Portfolio Value: ₹" + totalValue);
    }

    public void showTransactions() {
        System.out.println("\n--- Transactions ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

   
    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("portfolio.txt"))) {
            for (String symbol : holdings.keySet()) {
                writer.println(symbol + "," + holdings.get(symbol));
            }
            System.out.println("Portfolio saved!");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}


public class StockTradingPlatform {
    static Map<String, Stock> market = new HashMap<>();
    static Portfolio portfolio = new Portfolio();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        market.put("TCS", new Stock("TCS", 3500));
        market.put("INFY", new Stock("INFY", 1500));
        market.put("RELIANCE", new Stock("RELIANCE", 2500));

        int choice;

        do {
            updateMarket();

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("6. Save Portfolio");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayMarket();
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next().toUpperCase();
                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    if (market.containsKey(buySymbol)) {
                        portfolio.buyStock(market.get(buySymbol), buyQty);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next().toUpperCase();
                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    if (market.containsKey(sellSymbol)) {
                        portfolio.sellStock(market.get(sellSymbol), sellQty);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 4:
                    portfolio.showPortfolio(market);
                    break;

                case 5:
                    portfolio.showTransactions();
                    break;

                case 6:
                    portfolio.saveToFile();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
    public static void updateMarket() {
        for (Stock stock : market.values()) {
            stock.updatePrice();
        }
    }
    public static void displayMarket() {
        System.out.println("\n--- Market Data ---");
        for (Stock stock : market.values()) {
            System.out.println(stock);
        }
    }
}