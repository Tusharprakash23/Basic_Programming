package java8.iostream.lamda;

public class UnitConversion {
    public static void main(String[] args) {
        UnitConversionD fahrenheitToCelsius = (farehn) -> (farehn - 32) * 5.0 / 9.0;

        UnitConversionD cmToInch = (cm) -> cm * 0.393701;

        System.out.printf("100°F = %.2f°C%n", fahrenheitToCelsius.convertUnit(100));
        System.out.printf("100cm = %.2f inches%n", cmToInch.convertUnit(100));
       // Function<Double, Double> cmToInch = cm -> cm * 0.393701;
        System.out.printf("32°F = %.2f°C%n", fahrenheitToCelsius.convertUnit(32));
        System.out.printf("2.54cm = %.2f inches%n", cmToInch.convertUnit(2.54));
    }
}
