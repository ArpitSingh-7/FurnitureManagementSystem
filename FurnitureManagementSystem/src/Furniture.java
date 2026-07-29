public class Furniture {




    private int OrderId;
    private String FurnitureType;
    private int Qty;
    private double TotalAmt;
    private String PaymentMode;


    public Furniture(int orderId, String furnitureType, int qty, double totalAmt, String paymentMode) {
        OrderId = orderId;
        FurnitureType = furnitureType;
        Qty = qty;
        TotalAmt = totalAmt;
        PaymentMode = paymentMode;
    }


    public int getOrderId() {
        return OrderId;
    }

    public String getFurnitureType() {
        return FurnitureType;
    }

    public int getQty() {
        return Qty;
    }

    public double getTotalAmt() {
        return TotalAmt;
    }

    public String getPaymentMode() {
        return PaymentMode;
    }

    public void setOrderId(int orderId) {
        OrderId = orderId;
    }

    public void setFurnitureType(String furnitureType) {
        FurnitureType = furnitureType;
    }

    public void setQty(int qty) {
        Qty = qty;
    }

    public void setTotalAmt(double totalAmt) {
        TotalAmt = totalAmt;
    }

    public void setPaymentMode(String paymentMode) {
        PaymentMode = paymentMode;
    }

    public void displayFurniture(){
        System.out.println(OrderId+" "+FurnitureType+" "+ Qty+" "+ TotalAmt+" "+PaymentMode);
    }

}
