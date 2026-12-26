import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;

public class MilkSlipPricingEngine {
    private static final BigDecimal ONE_DECIMAL = new BigDecimal("0.1");
    private static final BigDecimal TWO_DECIMALS = new BigDecimal("0.01");

    public static void main(String[] args) {
        Path csvFile = args.length == 0
                ? Path.of("data", "golden_cases.csv")
                : Path.of(args[0]);

        BigDecimal total = BigDecimal.ZERO;
        int acceptedCount = 0;
        int correctCount = 0;

        System.out.println("Task 2: Milk Slip Pricing Engine");
        System.out.println();
        System.out.println("ACCEPTED MILK");
        System.out.println("Case | Calculated amount | Expected amount | Check");

        try (BufferedReader reader = Files.newBufferedReader(csvFile)) {
            String line = reader.readLine(); // Skip the CSV header.
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                String[] columns = line.split(",", -1);
                String caseId = columns[0].trim();
                String litresText = columns[3].trim();
                String status = columns[7].trim();
                String expectedRateText = columns[8].trim();
                String expectedAmountText = columns[9].trim();
                String why = columns[10].trim();

                if ("ACCEPTED".equals(status)) {
                    BigDecimal litres = new BigDecimal(litresText)
                            .setScale(1, RoundingMode.HALF_UP);
                    BigDecimal expectedRate = new BigDecimal(expectedRateText);
                    BigDecimal calculatedAmount = litres.multiply(expectedRate)
                            .setScale(2, RoundingMode.HALF_UP);
                    BigDecimal expectedAmount = new BigDecimal(expectedAmountText);

                    boolean correct = calculatedAmount.compareTo(expectedAmount) == 0;
                    acceptedCount++;
                    if (correct) {
                        correctCount++;
                    }
                    total = total.add(calculatedAmount);

                    System.out.printf("%s | %s | %s | %s%n",
                            caseId, calculatedAmount.toPlainString(),
                            expectedAmount.toPlainString(), correct ? "OK" : "WRONG");
                }
            }

            System.out.println();
            System.out.println("NOT ACCEPTED");
            System.out.println("Case | Status | Why");

            // Read the file again to list every row that was not accepted.
            try (BufferedReader rejectedReader = Files.newBufferedReader(csvFile)) {
                rejectedReader.readLine();
                while ((line = rejectedReader.readLine()) != null) {
                    if (line.isBlank()) {
                        continue;
                    }
                    String[] columns = line.split(",", -1);
                    String status = columns[7].trim();
                    if (!"ACCEPTED".equals(status)) {
                        System.out.printf("%s | %s | %s%n",
                                columns[0].trim(), status, columns[10].trim());
                    }
                }
            }

            System.out.println();
            System.out.println("SUMMARY");
            System.out.printf("Accepted rows checked: %d%n", acceptedCount);
            System.out.printf("Correct comparisons: %d/%d%n", correctCount, acceptedCount);
            System.out.printf("Total of accepted amounts: Rs. %s%n", total.setScale(2).toPlainString());
            System.out.println();
            System.out.println("PROGRAM EXPLANATION");
            System.out.println("Compile the program with javac and run it with java, passing the CSV file path if it is not in the default data folder.");
            System.out.println("The program reads the CSV one line at a time and skips the header and blank lines.");
            System.out.println("It processes only rows whose expected status is ACCEPTED.");
            System.out.println("For each accepted row, it rounds litres to one decimal place using HALF_UP before multiplying by expected_rate.");
            System.out.println("It then rounds the calculated amount to two decimal places using HALF_UP and compares it with expected_amount.");
            System.out.println("Rows with any other status are printed with their status and the reason in the why column.");
            System.out.println("BigDecimal is used instead of double because it represents decimal money values accurately and avoids binary floating-point rounding errors.");
        } catch (IOException | NumberFormatException ex) {
            System.err.println("Could not process the CSV file: " + ex.getMessage());
            System.exit(1);
        }
    }
}
