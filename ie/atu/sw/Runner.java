package ie.atu.sw;

public class Runner {
	public static void main(String[] args) throws Throwable{
		AbstractCypher cypher = new RSACypher();

		byte[] s = new String("Flores no cabelo solto da Dolores").getBytes("UTF-8");
		byte[] t = cypher.encrypt(s);
		
		System.out.println(new String(t));
		System.out.println(new String(cypher.decrypt(t)));
	}
}