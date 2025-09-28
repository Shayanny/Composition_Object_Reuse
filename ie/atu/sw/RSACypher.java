package ie.atu.sw;

import java.security.*;
import javax.crypto.*;

public class RSACypher{
	private KeyPair keyRing;
	private Cipher cypher;
	
	public RSACypher() throws Throwable{
		KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA"); 
		keyGen.initialize(2048);
		keyRing = keyGen.generateKeyPair();
		cypher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
	}
	
	public byte[] encrypt(byte[] plainText) throws Throwable {
		cypher.init(Cipher.ENCRYPT_MODE, keyRing.getPublic());
		return cypher.doFinal(plainText);
	}

	public byte[] decrypt(byte[] cypherText) throws Throwable {
		cypher.init(Cipher.DECRYPT_MODE, keyRing.getPrivate());
		return cypher.doFinal(cypherText);
	}
}