package model;

public class TotalCostWithTax {
    private double tax;
    private Parcel parcel;
    

    public TotalCostWithTax(double tax){
        this.tax = tax;
    }
    public double calculateTotalWithTax(){
        double ultimateCost = parcel.totalCost() + tax;
    }
}
