import java.util.ArrayList;
import java.util.Scanner;
class AssetManager {
    private ArrayList<Asset> list = new ArrayList<>();

    public void addAsset(Asset a) { list.add(a); }

    public void showValue(Asset a) {
        System.out.printf(" >> Giá trị thực tế sau khấu hao: %,.0f VND\n", a.getMarketValue());
    }

    public void search(String code) {
        System.out.println("Kết quả tìm kiếm theo mã [" + code + "]:");
        for (Asset a : list) {
            if (a.assetCode.equalsIgnoreCase(code)) {
                a.showInfo();
                showValue(a);
            }
        }
    }

    public void search(double minPrice) {
        System.out.println("Tài sản có giá gốc cao hơn " + minPrice + ":");
        for (Asset a : list) {
            if (a.purchasePrice >= minPrice) {
                a.showInfo();
                showValue(a);
            }
        }
    }

    public ArrayList<Asset> getList() { return list; }
}