/**
 * 
 */
package com.feedback.admin.jwt;

import java.security.Key;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;

final public class EncodeDecodeService {

	private static EncodeDecodeService INSTANCE = null;
	private static final String ALGO = "AES";
	private static final byte[] keyValue = new byte[] { 'd', 'h', 'r', 'u', 'i', 's', 'b', 's', 'a', 'n', 'u', 'm', 'a',
			'c', 'h', 'a' };

	private EncodeDecodeService() {
		if (INSTANCE != null) {
			throw new IllegalStateException("Already instantiated");
		}
	}

	public static EncodeDecodeService getInstance() {
		if (INSTANCE == null) { // Check 1
			synchronized (EncodeDecodeService.class) {
				if (INSTANCE == null) { // Check 2
					INSTANCE = new EncodeDecodeService();
				}
			}
		}
		return INSTANCE;
	}

	public Object clone() throws CloneNotSupportedException {
		throw new CloneNotSupportedException("Cannot clone instance of this class");
	}

//    	String encData = new EncodeDecodeService().encrypt("bhanu");
//    	System.out.println(encData);
//    	System.out.println(new EncodeDecodeService().decrypt(encData));

	/**
	 * Encrypt a string with AES algorithm.
	 *
	 * @param data is a string
	 * @return the encrypted string rv/nfSo9W3lulyZLfOL7rg==
	 * 
	 */
	@SuppressWarnings("restriction")
	public final String encrypt(String data) throws Exception {
		Key key = generateKey();
		Cipher c = Cipher.getInstance(ALGO);
		c.init(Cipher.ENCRYPT_MODE, key);
		byte[] encVal = c.doFinal(data.getBytes());
		return new BASE64Encoder().encode(encVal);
	}

	/**
	 * Decrypt a string with AES algorithm.
	 *
	 * @param encryptedData is a string
	 * @return the decrypted string
	 */
	public final String decrypt(String encryptedData) throws Exception {
		Key key = generateKey();
		Cipher c = Cipher.getInstance(ALGO);
		c.init(Cipher.DECRYPT_MODE, key);
		@SuppressWarnings("restriction")
		byte[] decordedValue = new BASE64Decoder().decodeBuffer(encryptedData);
		byte[] decValue = c.doFinal(decordedValue);
		return new String(decValue);
	}

	/**
	 * Generate a new encryption key.
	 */
	private static Key generateKey() throws Exception {
		return new SecretKeySpec(keyValue, ALGO);
	}

}