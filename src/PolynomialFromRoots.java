package src;

import java.util.LinkedHashMap;
import java.util.Map;

public class PolynomialFromRoots {
    public static void main(String[] args) {
        // Example: Roots of the polynomial
        double[] roots = {4.0, 7.0, 12.0, 39.0};

        // Generate polynomial coefficients
        Map<String, Object> polynomial = generatePolynomialFromRoots(roots);

        // Print the polynomial in JSON-like format
        System.out.println(toJsonString(polynomial, 4));
    }

    public static Map<String, Object> generatePolynomialFromRoots(double[] roots) {
        Map<String, Object> polynomial = new LinkedHashMap<>();
        StringBuilder equation = new StringBuilder();

        // Start with the constant term
        double constantTerm = 1.0;

        // Build the equation and calculate the constant term
        for (double root : roots) {
            constantTerm *= -root;
            if (equation.length() > 0) {
                equation.insert(0, " + ");
            }
            equation.insert(0, String.format("(x - %.2f)", root));
        }

        // Add the equation and constant term to the map
        polynomial.put("equation", equation.toString());
        polynomial.put("constantTerm", constantTerm);

        return polynomial;
    }

    // Simple JSON-like pretty print
    public static String toJsonString(Map<String, Object> map, int indent) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append(" ".repeat(indent))
              .append("\"").append(entry.getKey()).append("\": ");
            if (entry.getValue() instanceof String) {
                sb.append("\"").append(entry.getValue()).append("\"");
            } else {
                sb.append(entry.getValue());
            }
            sb.append(",\n");
        }
        if (!map.isEmpty()) sb.setLength(sb.length() - 2); // Remove last comma
        sb.append("\n}");
        return sb.toString();
    }
}
