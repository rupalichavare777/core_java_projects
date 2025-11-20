package kycdocumentverification;

public class Main {
public static void main(String[] args) {
	Document passport=new Document("PASSPORT", "A12345678", "USA", "2026-05-01");
	
	KYCVerificationEngine engine=new KYCVerificationEngine();
	engine.addValidator(new PassportValidator());
	engine.addValidator(new ID_Card_Validator());
	engine.addValidator(new LicenceValidator());
	
    boolean result = engine.verify(passport);

    
    if(result) System.out.println("KYC Verified Successfully ✔");
    else System.out.println("KYC Verification Failed ❌");
}
}
