package model;

public class Sales {
    private String salesID;
    private String userID;
    private String product;
    private int quantity;
    private Double price;

    public Sales() {
    }

    public Sales(String salesID, String userID, String product, int quantity, Double price) {
        this.salesID = salesID;
        this.userID = userID;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    public String getSalesID() { return salesID; }

    public void setSalesID(String salesID) { this.salesID = salesID; }

    public String getUserID() { return userID; }

    public void setUserID(String userID) { this.userID = userID; }

    public String getProduct() { return product; }

    public void setProduct(String product) { this.product = product; }

    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Double getPrice() { return price; }

    public void setPrice(Double price) { this.price = price; }

    @Override
    public String toString() {
        return salesID + "," + userID + "," + product + "," + quantity + "," + price;
    }
}
