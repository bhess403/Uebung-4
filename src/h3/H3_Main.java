package h3;

public class H3_Main {

    public static void main(String[] args) {

        float CelciusFloat = 14.2F;
        float FahrenheitFloat = 32F;
        double CelciusDouble = 0.0;
        double FahrenheitDouble = 0.0;

        FahrenheitFloat = (CelciusFloat * 9 / 5) + 32;

        System.out.println("Aus " + CelciusFloat + "°C wird: " + FahrenheitFloat + "°F");

    }
}
