class AdminStaff extends Staff implements ICapability {
    private double bonus;

    public AdminStaff(String id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        System.out.println("Đánh giá Admin: Dựa trên hiệu quả hỗ trợ và quản lý hồ sơ.");
    }

    public void setBonus(double bonus) { this.bonus = bonus; }
}