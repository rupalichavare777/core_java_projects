package kycdocumentverification;

public class PassportValidator extends Base_Validator{

	@Override
	public boolean validate(Document doc) {
		if(!doc.getCountry().equals("USA")) return false;      // US passport only
        if(doc.getDocNumber().length() != 9) return false;     // passport number length rule
        if(isExpired(doc.getExpiryDate())) return false;       // common rule from parent

        return true;
	}

}
