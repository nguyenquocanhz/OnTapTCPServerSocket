package utils;

public class CalculationUtils {


    public CalculationUtils() {
    }

    // là số nguyên tố
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // là số chẵn

    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    // là số lẻ

    public static boolean isOdd(int n) {
        return n % 2 != 0;
    }

    // Tính tổng các chữ số của một số nguyên

    public static int sumOfDigits(int n) {
        int sum = 0;
        n = Math.abs(n); // Đảm bảo n là số dương
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }


    // Tính tích các chữ số của một số nguyên

    public static int productOfDigits(int n) {
        int product = 1;
        n = Math.abs(n); // Đảm bảo n là số dương
        while (n > 0) {
            product *= n % 10;
            n /= 10;
        }
        return product;
    }


    // Tính số chữ số của một số nguyên

    public static int countOfDigits(int n) {
        int count = 0;
        n = Math.abs(n); // Đảm bảo n là số dương
        if (n == 0) {
            return 1; // Số 0 có 1 chữ số
        }
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }


    // Tính ước số chung lớn nhất (GCD) của hai số nguyên

    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Tính bội số chung nhỏ nhất (LCM) của hai số nguyên


    public static int lcm(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        if (a == 0 || b == 0) {
            return 0; // LCM không xác định cho số 0
        }
        return (a / gcd(a, b)) * b;
    }

    // Kiểm tra số hoàn hảo

    public static boolean isPerfectNumber(int n) {
        if (n <= 1) {
            return false;
        }
        int sum = 1; // 1 luôn là ước số của mọi số nguyên dương
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                sum += i;
                if (i != n / i) {
                    sum += n / i;
                }
            }
        }
        return sum == n;
    }

    // Tính tổng các ước số của một số nguyên


    public static int sumOfDivisors(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Input must be a positive integer.");
        }
        int sum = 0;
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                sum += i;
                if (i != n / i) {
                    sum += n / i;
                }
            }
        }
        return sum;
    }


    // Tính tích các ước số của một số nguyên


    public static long productOfDivisors(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Input must be a positive integer.");
        }
        long product = 1;
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                product *= i;
                if (i != n / i) {
                    product *= n / i;
                }
            }
        }
        return product;
    }


    // Đếm số ước số của một số nguyên

    public static int countOfDivisors(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Input must be a positive integer.");
        }
        int count = 0;
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                count++;
                if (i != n / i) {
                    count++;
                }
            }
        }
        return count;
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

}
