import java.util.ArrayList;
import java.util.Scanner;
public class TechAssetApp {
    public static void main(String[] args) {
        AssetManager manager = new AssetManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- TECHASSET MANAGEMENT SYSTEM ---");
            System.out.println("1. Nhập Máy tính");
            System.out.println("2. Nhập Thiết bị mạng");
            System.out.println("3. Xuất báo cáo tài sản");
            System.out.println("4. Tìm theo mã (String Overloading)");
            System.out.println("5. Tìm theo giá tối thiểu (double Overloading)");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Mã: "); String cCode = sc.nextLine();
                    System.out.print("Tên: "); String cName = sc.nextLine();
                    System.out.print("Giá gốc: "); double cPrice = Double.parseDouble(sc.nextLine());
                    System.out.print("CPU: "); String cpu = sc.nextLine();
                    System.out.print("RAM: "); int ram = Integer.parseInt(sc.nextLine());
                    manager.addAsset(new Computer(cCode, cName, cPrice, cpu, ram));
                    break;
                case 2:
                    System.out.print("Mã: "); String nCode = sc.nextLine();
                    System.out.print("Tên: "); String nName = sc.nextLine();
                    System.out.print("Giá gốc: "); double nPrice = Double.parseDouble(sc.nextLine());
                    System.out.print("Số cổng: "); int ports = Integer.parseInt(sc.nextLine());
                    manager.addAsset(new NetworkDevice(nCode, nName, nPrice, ports));
                    break;
                case 3:
                    for (Asset a : manager.getList()) {
                        a.showInfo();
                        manager.showValue(a);
                    }
                    break;
                case 4:
                    System.out.print("Nhập mã cần tìm: ");
                    manager.search(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Nhập mức giá tối thiểu: ");
                    manager.search(Double.parseDouble(sc.nextLine()));
                    break;
            }
        } while (choice != 0);
    }
}