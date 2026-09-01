package application14;

import exercicio13_PriceTag.ImportedProduct;
import exercicio13_PriceTag.Product;
import exercicio13_PriceTag.UsedProduct;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        List<Product> list = new ArrayList<>();

        System.out.print("Enter the number of products: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("Product #" + i + " data:");

            System.out.print("Common, used or imported (c/u/i)? ");
            char type = sc.next().charAt(0);

            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            if (type == 'i') {

                System.out.print("Customs fee: ");
                double customsFee = sc.nextDouble();

                Product product = new ImportedProduct(
                        name,
                        price,
                        customsFee
                );

                list.add(product);

            } else if (type == 'u') {

                System.out.print("Manufacture date (DD/MM/YYYY): ");
                Date manufactureDate;

                try {
                    manufactureDate = sdf.parse(sc.next());

                    Product product = new UsedProduct(
                            name,
                            price,
                            manufactureDate
                    );

                    list.add(product);

                } catch (Exception e) {
                    System.out.println("Invalid date.");
                }

            } else {

                Product product = new Product(
                        name,
                        price
                );

                list.add(product);
            }
        }

        System.out.println();
        System.out.println("PRICE TAGS:");

        for (Product product : list) {
            System.out.println(product.priceTag());
        }

        sc.close();
    }
}