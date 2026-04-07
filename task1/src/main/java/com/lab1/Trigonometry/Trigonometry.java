package com.lab1.Trigonometry;

public class Trigonometry {

    public Trigonometry(){
        
    }

    public static double sec(double x, int terms) {
        if (terms <= 0) {
            throw new IllegalArgumentException("terms must be positive");
        }
        if ((Math.abs(x) >= ((Math.PI / 2) - 1e-3)) && (Math.abs(x) <= ((Math.PI / 2) + 1e-3))){
            throw new IllegalArgumentException("|x| must be less than π/2");
        }

        double sum = 0.0;
        // Count cos(x) first in Maclaren stary
        for (int n = 0; n <= terms; n++){
            sum += (Math.pow(-1,n) * Math.pow(x, 2*n))/(factorial(2*n));
        }
        return 1.0/sum;
    }

   
    private static double factorial(double n) {
        double result = 1;

        for (double i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}