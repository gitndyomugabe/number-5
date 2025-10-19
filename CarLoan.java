package question5;
public class CarLoan extends Loan {
    private String car_lien;
    public CarLoan(){ super(); this.amount=0; this.loan_id=""; this.cust_name=""; }
    public void setCarLien(String lien){ this.car_lien = lien; }
    public String getCarLien(){ return car_lien; }
    @Override public String loanType(){ return "CarLoan"; }
}