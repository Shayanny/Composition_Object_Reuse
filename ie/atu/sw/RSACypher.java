package ie.atu.sw;

import java.security.*;
import javax.crypto.*;

public class RSACypher extends AbstractCypher{
	private KeyPair keyRing;
	
	public RSACypher() throws Throwable{
		super();
		KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA"); 
		keyGen.initialize(2048);
		keyRing = keyGen.generateKeyPair();
		super.setCypher(Cipher.getInstance("RSA/ECB/PKCS1Padding"));
	}
}