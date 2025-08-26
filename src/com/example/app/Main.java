package com.example.app;

// Diğer paketteki sınıfları kullanmak için import ediyoruz.
import com.example.shapes.Shape;
import com.example.shapes.ShapeFactory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Alan Hesaplayıcı ---");
            System.out.print("Şekil tipi girin (dikdörtgen, daire) veya çıkmak için 'exit' yazın: ");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("exit")) {
                break;
            }

            Shape shape = null;
            try {
                if (choice.equalsIgnoreCase("dikdörtgen")) {
                    System.out.print("Genişlik: ");
                    double width = scanner.nextDouble();
                    System.out.print("Yükseklik: ");
                    double height = scanner.nextDouble();
                    scanner.nextLine(); // new line karakterini tüketmek için
                    shape = ShapeFactory.createShape("dikdörtgen", width, height);
                } else if (choice.equalsIgnoreCase("daire")) {
                    System.out.print("Yarıçap: ");
                    double radius = scanner.nextDouble();
                    scanner.nextLine(); // new line karakterini tüketmek için
                    shape = ShapeFactory.createShape("daire", radius);
                } else {
                    System.out.println("Geçersiz şekil tipi!");
                    continue;
                }

                if (shape != null) {
                    shape.displayInfo();
                    System.out.printf("Hesaplanan Alan: %.2f%n", shape.calculateArea());
                } else {
                    System.out.println("Şekil oluşturulamadı. Lütfen parametreleri kontrol edin.");
                }

            } catch (Exception e) {
                System.out.println("Hatalı giriş yaptınız. Lütfen sayısal bir değer girin.");
                scanner.nextLine(); // Hatalı girişi temizlemek için
            }
        }
        System.out.println("Programdan çıkılıyor...");
        scanner.close();
    }
}