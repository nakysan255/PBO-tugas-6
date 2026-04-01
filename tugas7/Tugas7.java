package com.mycompany.tugas7;
import java.util.Scanner;

public class Tugas7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== Sistem Persamaan Linear 2x2 ===");
        System.out.println("Persamaan: ax + by = e");
        System.out.println("           cx + dy = f");
        System.out.println("===================================");

        LinearEquation eq = new LinearEquation();  // constructor kosong

        System.out.print("Masukkan a: ");
        eq.setA(input.nextDouble());
        System.out.print("Masukkan b: ");
        eq.setB(input.nextDouble());
        System.out.print("Masukkan c: ");
        eq.setC(input.nextDouble());
        System.out.print("Masukkan d: ");
        eq.setD(input.nextDouble());
        System.out.print("Masukkan e: ");
        eq.setE(input.nextDouble());
        System.out.print("Masukkan f: ");
        eq.setF(input.nextDouble());

        System.out.println("\n--- Hasil ---");
        if (eq.isSolvable()) {
            System.out.printf("x = %.4f%n", eq.getX());
            System.out.printf("y = %.4f%n", eq.getY());
        } else {
            System.out.println("Persamaan tidak memiliki solusi");
        }
        input.close();
    }
}