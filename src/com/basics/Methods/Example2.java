package com.basics.Methods;

public class Example2 {

    static int sumOfTerms (int n){
        return n * (n+1) / 2;
    }
    public static void main(String[] args) {
        // First way is to store into a variable & then print
        int sum = sumOfTerms( 10);
        System.out.println(sum);
        // Second way is to directly print it
        System.out.println(sumOfTerms( 100));

    }
}
