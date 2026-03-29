class Computer extends Asset {
    private String cpu;
    private int ram;

    public Computer(String assetCode, String name, double purchasePrice, String cpu, int ram) {
        super(assetCode, name, purchasePrice); // Gọi constructor cha
        this.cpu = cpu;
        this.ram = ram;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * 0.8;
    }
}