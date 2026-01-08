package utils;

public class MathUtils {

    public MathUtils() {
    }
    // Phép cộng
    public static int add(int a, int b) {
        return a + b;
    }
    // Phép trừ
    public static int subtract(int a, int b) {
        return a - b;
    }
    // Phép nhân
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Phép chia
    public static double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return (double) a / b;
    }

    // Tính giai thừa


    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Tính lũy thừa


    public static double power(double base, int exponent) {
        return Math.pow(base, exponent);
    }
    // Tính căn bậc hai


    public static double squareRoot(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("Square root of negative number is not defined.");
        }
        return Math.sqrt(value);
    }
    // Tính giá trị tuyệt đối


    public static int absolute(int value) {
        return Math.abs(value);
    }


    // Tính logarit cơ số 10


    public static double log10(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Logarithm is not defined for non-positive numbers.");
        }
        return Math.log10(value);
    }


    // Tính sin của một góc (đơn vị: radian)


    public static double sine(double radians) {
        return Math.sin(radians);
    }


    // Tính cos của một góc (đơn vị: radian)

    public static double cosine(double radians) {
        return Math.cos(radians);
    }

    // Tính tan của một góc (đơn vị: radian)


    public static double tangent(double radians) {
        return Math.tan(radians);
    }


    // Tính giai thừa sử dụng đệ quy


    public static long factorialRecursive(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }


    // Tính lũy thừa sử dụng đệ quy

    public static double powerRecursive(double base, int exponent) {
        if (exponent < 0) {
            return 1 / powerRecursive(base, -exponent);
        }
        if (exponent == 0) {
            return 1;
        }
        return base * powerRecursive(base, exponent - 1);
    }

    // Tính sin của một góc sử dụng chuỗi Taylor

    public static double sineTaylor(double radians, int terms) {
        double sineValue = 0;
        for (int n = 0; n < terms; n++) {
            double term = Math.pow(-1, n) * Math.pow(radians, 2 * n + 1) / factorial(2 * n + 1);
            sineValue += term;
        }
        return sineValue;
    }

    // Tính cos của một góc sử dụng chuỗi Taylor

    public static double cosineTaylor(double radians, int terms) {
        double cosineValue = 0;
        for (int n = 0; n < terms; n++) {
            double term = Math.pow(-1, n) * Math.pow(radians, 2 * n) / factorial(2 * n);
            cosineValue += term;
        }
        return cosineValue;
    }

    // Tính tan của một góc sử dụng chuỗi Taylor


    public static double tangentTaylor(double radians, int terms) {
        return sineTaylor(radians, terms) / cosineTaylor(radians, terms);
    }

    // Tính logarit cơ số e sử dụng chuỗi Taylor

    public static double naturalLogTaylor(double value, int terms) {
        if (value <= 0) {
            throw new IllegalArgumentException("Logarithm is not defined for non-positive numbers.");
        }
        double lnValue = 0;
        double x = (value - 1) / (value + 1);
        for (int n = 0; n < terms; n++) {
            double term = (2 * Math.pow(x, 2 * n + 1)) / (2 * n + 1);
            lnValue += term;
        }
        return lnValue;
    }


}
