import java.util.*;

// Stock Class
class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

// Transaction Class
class Transaction {
    String type; // BUY or SELL
    String stockName;
    int quantity;
    double price;

    Transaction(String type, String stockName, int quantity, double price) {
        this.type = type;
        this.stockName = stockName;
        this.quantity = quantity;
        this.price = price;
    }
}

// User Class
class User {
    double balance;
    HashMap<String, Integer> portfolio;
    ArrayList<Transaction> history;

    User(double balance) {
        this.balance = balance;
        portfolio = new HashMap<>();
        history = new ArrayList<>();
    }

    void buyStock(Stock stock, int qty) {
        double cost = stock.price * qty;

        if (balance >= cost) {
            balance -= cost;
            portfolio.put(stock.name, portfolio.getOrDefault(stock.name, 0) + qty);
            history.add(new Transaction("BUY", stock.name, qty, stock.price));
            System.out.println("Bought " + qty + " shares of " + stock.name);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void sellStock(Stock stock, int qty) {
        if (portfolio.getOrDefault(stock.name, 0) >= qty) {
            balance += stock.price * qty;
            portfolio.put(stock.name, portfolio.get(stock.name) - qty);
            history.add(new Transaction("SELL", stock.name, qty, stock.price));
            System.out.println("Sold " + qty + " shares of " + stock.name);
        } else {
            System.out.println("Not enough shares!");
        }
    }

    void showPortfolio() {
        System.out.println("\n--- Portfolio ---");
        for (String stock : portfolio.keySet()) {
            System.out.println(stock + ": " + portfolio.get(stock) + " shares");
        }
        System.out.println("Balance: ₹" + balance);
    }

    void showTransactions() {
        System.out.println("\n--- Transaction History ---");
        for (Transaction t : history) {
            System.out.println(t.type + " " + t.stockName + " Qty: " + t.quantity + " Price: " + t.price);
        }
    }
}

// Main Class
public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample Market Data
        ArrayList<Stock> market = new ArrayList<>();
        market.add(new Stock("TCS", 3500));
        market.add(new Stock("INFY", 1500));
        market.add(new Stock("RELIANCE", 2800));

        User user = new User(100000); // Initial balance

        while (true) {
            System.out.println("\n===== STOCK TRADING MENU =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("6. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Market Data ---");
                    for (int i = 0; i < market.size(); i++) {
                        System.out.println(i + ". " + market.get(i).name + " - ₹" + market.get(i).price);
                    }
                    break;

                case 2:
                    System.out.print("Enter stock index: ");
                    int buyIndex = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();
                    user.buyStock(market.get(buyIndex), buyQty);
                    break;

                case 3:
                    System.out.print("Enter stock index: ");
                    int sellIndex = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();
                    user.sellStock(market.get(sellIndex), sellQty);
                    break;

                case 4:
                    user.showPortfolio();
                    break;

                case 5:
                    user.showTransactions();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}