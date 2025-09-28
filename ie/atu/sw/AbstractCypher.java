package ie.atu.sw;

import java.security.Key;

import javax.crypto.Cipher;

public class AbstractCypher {

	private Cipher cypher;

	public AbstractCypher() {
		super();
	}

	public byte[] encrypt(byte[] plainText, Key key) throws Throwable {
		getCypher().init(Cipher.ENCRYPT_MODE, key);
		return getCypher().doFinal(plainText);
	}

	public byte[] decrypt(byte[] cypherText,Key key) throws Throwable {
		getCypher().init(Cipher.DECRYPT_MODE, key);
		return getCypher().doFinal(cypherText);
	}

	@SuppressWarnings("removal")
	protected void finalise() throws Throwable {
		this.finalize();
	}

	protected Cipher getCypher() {
		return cypher;
	}

	protected void setCypher(Cipher cypher) {
		this.cypher = cypher;
	}

}