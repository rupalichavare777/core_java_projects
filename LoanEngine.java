package loan_eligibility_decision;
//Loan Engine — Composition + Polymorphism

import java.util.ArrayList;
import java.util.List;

public class LoanEngine {
	private List<LoanRule> rules=new ArrayList<LoanRule>();
	public void addRule(LoanRule rule) {
		rules.add(rule);
	}
	
	public boolean evaluate(Customer c,double loanAmount) {
		for(LoanRule rule:rules) {
            if(!rule.isEligible(c, loanAmount)) return false;
		}
		return true;
	}

}
