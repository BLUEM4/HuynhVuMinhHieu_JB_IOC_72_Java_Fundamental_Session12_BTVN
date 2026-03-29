import java.util.ArrayList;
import java.util.Scanner;

abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    // Phương thức trừu tượng tính giá trị thị trường sau khấu hao
    public abstract double getMarketValue();

    public void showInfo() {
        System.out.printf("Mã: %-8s Tên: %-15s Giá gốc: %,.0f", assetCode, name, purchasePrice);
    }
}