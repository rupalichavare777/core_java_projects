package kycdocumentverification;

public class LicenceValidator extends Base_Validator{

	@Override
	public boolean validate(Document doc) {
		  if(!doc.getDocNumber().startsWith("DL")) return false; // must start with DL
	        if(isExpired(doc.getExpiryDate())) return false;
	        return true;
	}

}
