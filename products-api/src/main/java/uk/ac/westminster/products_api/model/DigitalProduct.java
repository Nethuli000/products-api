package uk.ac.westminster.products_api.model;

public class DigitalProduct extends Product implements Discountable {

    private double discountRate = 0.0;
    private double discountedPrice;
    private String downloadUrl;
    private double fileSizeMB;

    @Override
    public void applyDiscount(double rate) {
        if (rate < 0 || rate > 1) {
            throw new IllegalArgumentException("Invalid discount rate");
        }

        this.discountRate = rate;
    }

    @Override
    public double getDiscountedPrice() {
        return getPrice() * (1 - discountRate);
    }

    public DigitalProduct(){
        super();
    }

    public DigitalProduct(Long id, String name, double price,String downloadUrl){
        super(id,name,price);
        this.downloadUrl =downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }

    public String getDownloadUrl(){
        return downloadUrl;
    }

    public double getFileSizeMB(){
        return fileSizeMB;
    }

    @Override
    public String getSummary() {
        return "Digital: " + getName()
                + " | Download: " + downloadUrl;
    }
}
