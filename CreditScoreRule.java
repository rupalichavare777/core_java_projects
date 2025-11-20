package loan_eligibility_decision;
//4️⃣ Multiple Loan Rules (Overriding + Polymorphism)

public class CreditScoreRule extends BaseLoanRule{

	@Override
	public boolean isEligible(Customer c, double loanAmount) {
		// TODO Auto-generated method stub
		return c.getCreditScore()>=650;
	}

}
