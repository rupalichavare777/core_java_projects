package kycdocumentverification;

public class ID_Card_Validator extends Base_Validator{

	@Override
	public boolean validate(Document doc) {
		 if(doc.getDocNumber().length() != 8) return false;     
	        if(isExpired(doc.getExpiryDate())) return false;

	        return true;
	}

}
