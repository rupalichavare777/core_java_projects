package kycdocumentverification;

public class Document {

	private String docType;
	private String docNumber;
	private String country;
	private String expiryDate;
	public Document(String docType, String docNumber, String country, String expiryDate) {
		super();
		this.docType = docType;
		this.docNumber = docNumber;
		this.country = country;
		this.expiryDate = expiryDate;
	}
	public String getDocType() {
		return docType;
	}
	
	public String getDocNumber() {
		return docNumber;
	}
	
	public String getCountry() {
		return country;
	}
	
	public String getExpiryDate() {
		return expiryDate;
	}
	
	
	
}
