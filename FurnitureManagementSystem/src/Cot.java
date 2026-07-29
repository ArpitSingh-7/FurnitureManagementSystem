public class Cot extends Furniture{

    private String CotType;
    private int Capacity;
    private double Rate;

    public Cot(int orderId, String furnitureType, int qty, double totalAmt, String paymentMode, String cotType, int capacity, double rate) {
        super(orderId, furnitureType, qty, totalAmt, paymentMode);
        CotType = cotType;
        Capacity = capacity;
        Rate = rate;
    }

    @Override
    public void displayFurniture() {
        System.out.println("Furniture type is Cot "+" and cot type is "+CotType+" and cot capacity is "+ Capacity+" and cot rate is "+Rate);
        super.displayFurniture();
    }
}
