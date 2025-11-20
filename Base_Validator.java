package kycdocumentverification;

public abstract class Base_Validator implements DocumentValidator{
	public abstract  boolean validate(Document doc);
	
	public boolean isExpired(String expiry) {
		return expiry.compareTo("2024-01-01")<0;
	}

}

//Abstraction hides common expiry validation.
