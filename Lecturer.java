class Lecturer extends Staff implements ICapability {
    private int teachingHours;

    public Lecturer(String id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200000);
    }

    @Override
    public void checkPerformance() {
        System.out.println("Đánh giá Giảng viên: Dựa trên giờ dạy và phản hồi sinh viên.");
    }

    public void setTeachingHours(int hours) { this.teachingHours = hours; }
}