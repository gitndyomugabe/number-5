package question5;
public class Main {
    public static void main(String[] args){
        CarLoan cl = new CarLoan();
        cl.setLoanId("CL001");
        cl.setCustName("Ainebyona Moses");
        cl.setAmount(5000000);
        cl.setLoanType("CarLoan");
        cl.setCarLien("Lien-12345");
        System.out.println("Loan ID: "+cl.getLoanId());
        System.out.println("Customer: "+cl.getCustName());
        System.out.println("Amount: "+cl.getAmount());
        System.out.println("Type: "+cl.getLoanType());
        System.out.println("Car lien: "+cl.getCarLien());
    }
}