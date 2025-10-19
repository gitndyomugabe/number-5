package question5;
public abstract class Loan {
    protected String loan_id;
    protected String loan_type;
    protected double amount;
    protected String cust_name;
    public Loan(){ this.amount = 0.0; }
    public void setLoanId(String id){ this.loan_id = id; }
    public void setCustName(String name){ this.cust_name = name; }
    public String getLoanId(){ return loan_id; }
    public String getCustName(){ return cust_name; }
    public void setAmount(double a){ this.amount = a; }
    public double getAmount(){ return amount; }
    public void setLoanType(String t){ this.loan_type = t; }
    public String getLoanType(){ return loan_type; }
    public abstract String loanType();
}