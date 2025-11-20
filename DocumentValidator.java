package kycdocumentverification;

public interface DocumentValidator {
	boolean validate(Document doc);

}

//Used so each validator can plug in easily (Passport, ID Card, License…)