public class NumberSystemConverter {

    private final String binary;

    public NumberSystemConverter(String binary) {
        this.binary = binary;
    }

    public double convert() {

        if (!isValidBinary()) {
            throw new IllegalArgumentException(
                    "Помилка: число не є двійковим!"
            );
        }

        String[] parts = binary.split("\\.");

        String intPart = parts[0];
        String fracPart = parts.length > 1 ? parts[1] : "";

        double result = 0;

        int power = intPart.length() - 1;

        for (char c : intPart.toCharArray()) {

            if (c == '1') {
                result += Math.pow(2, power);
            }

            power--;
        }

        double fracPower = -1;

        for (char c : fracPart.toCharArray()) {

            if (c == '1') {
                result += Math.pow(2, fracPower);
            }

            fracPower--;
        }

        return result;
    }

    // ✅ Перевірка
    private boolean isValidBinary() {

        return binary.matches("[01]+(\\.[01]+)?");
    }
}
