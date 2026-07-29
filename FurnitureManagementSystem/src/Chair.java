public class Chair extends Furniture{

    private String ChairType;
    private String Purpose;
    private double Rate;

    public Chair(int orderId, String furnitureType, int qty, double totalAmt, String paymentMode, String chairType, String purpose, double rate) {
        super(orderId, furnitureType, qty, totalAmt, paymentMode);
        ChairType = chairType;
        Purpose = purpose;
        Rate = rate;
    }

    @Override
    public void displayFurniture() {
        System.out.println("Furniture type is Chair"+" and chair type is "+ChairType+" and chair purpose is "+Purpose+" and chair rate is"+Rate);
        super.displayFurniture();
    }
}
