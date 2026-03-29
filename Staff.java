abstract class Staff {
    protected String id;
    protected String name;
    protected double baseSalary;

    public Staff(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Phương thức trừu tượng tính lương thực nhận
    public abstract double calculateTotalSalary();

    // Getter & Setter để phục vụ chức năng Update/Delete
    public String getId() { return id; }
    public void setName(String name) { this.name = name; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public void showInfo() {
        System.out.printf("ID: %-5s Tên: %-15s Lương CB: %,.0f", id, name, baseSalary);
    }
}