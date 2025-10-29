package model;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class Controller {

    private ArrayList<Product> productList;

    public Controller() {
        productList = new ArrayList<Product>();
    }

    public boolean registerProduct(String name, double price, int unitsAvailable) {
        return productList.add(new Product(name, price, unitsAvailable));
    }

    public String showProductList() {

        String list = "Los productos registrados en el sistema son: \n";

        for (int i = 0; i < productList.size(); i++) {

            list += (i + 1) + ". " + productList.get(i).getName() + "\n";

        }

        return list;

    }

    public String loadProductsFromTextFile(String filePath) {

        String msg = "\nNuevos productos cargados exitosamente desde el archivo proporcionado\n";

        File database = new File(filePath);

        try {
            BufferedReader reader = new BufferedReader(new FileReader(database));

            String text;

            while ((text = reader.readLine()) != null) {

                String[] line = text.split("-");
                String id = line[0];
                String name = line[1];
                double price = Double.parseDouble(line[2]);
                int units = Integer.parseInt(line[3]);

                Product myProduct = new Product(id, name, price, units);
                productList.add(myProduct);

            }

            reader.close();

        } catch (FileNotFoundException e) {
            msg = "Error ruta de archivo invalida";
        } catch (IOException e) {
            msg = "Error de lectura o escritura de archivos";
        }

        return msg;

    }

    public String saveProducts() {

        String msg = "\nProductos guardados exitosamente en el sistema\n";

        File datebase = new File("data\\Products.txt");

        try {
            ObjectOutputStream writer = new ObjectOutputStream(new FileOutputStream(datebase));

            for (Product product : productList) {
                writer.writeObject(product);
            }
            writer.close();

        } catch (FileNotFoundException e) {
            msg = "Error ruta de archivo invalida";

        } catch (IOException e) {
            msg = "Error de lectura o escritura de archivos";
        }

        return msg;

    }

    public String loadProducts() {

        String msg = "\nProductos cargados exitosamente en el sistema\n";

        File datebase = new File("data\\Products.txt");

        try {
            ObjectInputStream reader = new ObjectInputStream(new FileInputStream(datebase));
            
            Product myProduct;
            while((myProduct = (Product)reader.readObject())!=null){
                productList.add(myProduct);
            }
            reader.close();
                
        } catch (FileNotFoundException e) {
            msg = "Error ruta de archivo invalida";
        } catch (EOFException e){
            msg +="";
        } catch (IOException e) {
            msg = "Error de lectura o escritura de archivos";
        } catch (ClassNotFoundException e){
            msg = "Error clase no soportada";
        } 

        return msg;

    }

}
