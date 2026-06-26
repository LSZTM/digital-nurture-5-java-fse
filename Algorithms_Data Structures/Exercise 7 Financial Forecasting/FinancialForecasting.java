public class FinancialForecasting {
    static double forecastRecursive(double currentValue, double growthRate, int years) {
        if (years == 0) {
            return currentValue;
        }
        return forecastRecursive(currentValue, growthRate, years - 1) * (1 + growthRate);
    }

    static double forecastIterative(double currentValue, double growthRate, int years) {
        double result = currentValue;
        for (int i = 1; i <= years; i++) {
            result = result * (1 + growthRate);
        }
        return result;
    }

    public static void main(String[] args) {
        double currentValue = 10000;
        double growthRate = 0.08;
        int years = 5;

        System.out.printf("Recursive forecast: %.2f%n", forecastRecursive(currentValue, growthRate, years));
        System.out.printf("Optimized forecast: %.2f%n", forecastIterative(currentValue, growthRate, years));
        System.out.println("Recursive method is O(n), iterative method avoids recursion stack.");
    }
}
