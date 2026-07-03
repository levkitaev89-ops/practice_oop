public class Main {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        WarehouseInterface gui = new WarehouseInterface(warehouse);
        gui.setVisible(true);
    }
}