package service;

import model.Sales;
import util.FileUtil;
import util.InputUtil;

public class SalesService {
    Sales sales;
    private static final String FILE_PATH = "data/sales.txt";

    public void saveToFile() {
        FileUtil.writeToFile(FILE_PATH, sales.toString());
    }
    public void addSalesTransaction() {
        String salesID = InputUtil.getString("salesID");
        String userID = InputUtil.getString("userID");
        String product = InputUtil.getString("product");
        int quantity = InputUtil.getInt("quantity");
        Double price = InputUtil.getDouble("price");

        sales = new Sales();
        sales.setSalesID(salesID);
        sales.setUserID(userID);
        sales.setProduct(product);
        sales.setQuantity(quantity);
        sales.setPrice(price);

        System.out.println("Tao giao dich moi: ");
        saveToFile();
    }

    public void updateSalesTransaction() {
        String salesID = InputUtil.getString("salesID");
        String userID = InputUtil.getString("userID");
        String product = InputUtil.getString("product");
        int quantity = InputUtil.getInt("quantity");
        Double price = InputUtil.getDouble("price");

        sales = new Sales();
        sales.setSalesID(salesID);
        sales.setUserID(userID);
        sales.setProduct(product);
        sales.setQuantity(quantity);
        sales.setPrice(price);

        System.out.println("Chinh sua giao dich: ");
        saveToFile();
    }

    public void deleteSalesTransaction() {
        String salesID = InputUtil.getString("salesID");
        String userID = InputUtil.getString("userID");
        String product = InputUtil.getString("product");
        int quantity = InputUtil.getInt("quantity");
        Double price = InputUtil.getDouble("price");

        sales = new Sales();
        sales.setSalesID(salesID);
        sales.setUserID(userID);
        sales.setProduct(product);
        sales.setQuantity(quantity);
        sales.setPrice(price);

        System.out.println("Xoa giao dich: ");
        saveToFile();
    }
}