package h1;

public class H1_Main {

    public static void main(String[] args) {
        int zone = 8;
        double price = 2.0;

        switch (zone) {
            case 1:
                price = 2.0;
                System.out.println("Preis: " + price + "€");
                break;
            case 2:
                price = 2.35;
                System.out.println("Preis: " + price + "€");
                break;
            case 3:
            case 4:
                price = 2.85;
                System.out.println("Preis: " + price + "€");
                break;
            case 5:
                price = 3.55;
                System.out.println("Preis: " + price + "€");
                break;
            default:
                price = 4.0;
                System.out.println("Preis: " + price + "€");
        }

    }
}
