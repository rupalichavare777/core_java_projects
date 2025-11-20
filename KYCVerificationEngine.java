package kycdocumentverification;

import java.util.ArrayList;
import java.util.List;

public class KYCVerificationEngine {
	private List<DocumentValidator> validators =new ArrayList<DocumentValidator>();
	
	public void addValidator(DocumentValidator v) {
		validators.add(v);
	}
	
	public boolean verify(Document doc) {
		 for(DocumentValidator v : validators) {
	            if(v.validate(doc)) return true;       // polymorphic call
	        }
	        return false;
	}

}

//The engine holds validators (composition) and runs them polymorphically.