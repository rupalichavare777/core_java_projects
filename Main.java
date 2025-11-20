package loan_eligibility_decision;

public class Main {

	public static void main(String[] args) {
		Customer c=new Customer(80000, 700, "Full_time", "USA");
		
		LoanEngine engine=new LoanEngine();
		engine.addRule(new CreditScoreRule());
		engine.addRule(new IncomeRule());
		engine.addRule(new EmploymentRule());
		engine.addRule(new CountryRule());
		
		boolean approved= engine.evaluate(c, 30000);
		
		  if(approved) System.out.println("Loan Approved ✔");
	        else System.out.println("Loan Rejected ❌");
	}
}
