package com.java.practice.demo;

import java.security.Key;  
import javax.crypto.Cipher;  
import javax.crypto.spec.SecretKeySpec;  
import sun.misc.BASE64Decoder;  
import sun.misc.BASE64Encoder;  
  
/** 
 * ��������AES�ļ��ܺͽ��ܳ��� 
 *  
 * @author Steven 
 *  
 */  
public class AESencrp {  
  
    // �����㷨  
    private String ALGO;  
  
    // ������Կ  
    // private static final byte[] keyValue = new byte[] { 'T', 'h', 'e',  
    // 'B','e', 's', 't', 'S', 'e', 'c', 'r', 'e', 't', 'K', 'e', 'y' };  
    // 16λ�ļ�����Կ  
    private byte[] keyValue;  
  
    /** 
     * �������м��ܵĲ��� 
     *  
     * @param Data 
     * @return 
     * @throws Exception 
     */  
    public String encrypt(String Data) throws Exception {  
        Key key = generateKey();  
        Cipher c = Cipher.getInstance(ALGO);  
        c.init(Cipher.ENCRYPT_MODE, key);  
        byte[] encVal = c.doFinal(Data.getBytes());  
        String encryptedValue = new BASE64Encoder().encode(encVal);  
        return encryptedValue;  
    }  
  
    /** 
     * �������н��ܵĲ��� 
     *  
     * @param encryptedData 
     * @return 
     * @throws Exception 
     */  
    public String decrypt(String encryptedData) throws Exception {  
        Key key = generateKey();  
        Cipher c = Cipher.getInstance(ALGO);  
        c.init(Cipher.DECRYPT_MODE, key);  
        byte[] decordedValue = new BASE64Decoder().decodeBuffer(encryptedData);  
        byte[] decValue = c.doFinal(decordedValue);  
        String decryptedValue = new String(decValue);  
        return decryptedValue;  
    }  
  
    /** 
     * ������Կ���㷨����Key 
     *  
     * @return 
     * @throws Exception 
     */  
 /*   

    public void setALGO(String aLGO) {  
        ALGO = aLGO;  
    }  
  
    public byte[] getKeyValue() {  
        return keyValue;  
    }  
      
   */ 
    
    public void setALGO(String aLGO) {  
        ALGO = aLGO;  
    }  
    
    public void setKeyValue(byte[] keyValue) {  
        this.keyValue = keyValue;  
    }  
    
    private Key generateKey() throws Exception {  
        Key key = new SecretKeySpec(keyValue, ALGO);  
        return key;  
    } 
    
    public static void main(String[] args) throws Exception {  
        // �����ӽ���  
        AESencrp aes = new AESencrp();  
        // ���üӽ����㷨  
        aes.setALGO("AES");  
        // ���üӽ�����Կ  
        aes.setKeyValue("U6!LZyPfl0#uF4z1".getBytes());  
        // Ҫ���м��ܵ�����  
        String context = "{\"mobile\":\"13811112222\",\"t\":\"1498008179\"}"; 
         // ���м��ܺ���ַ���         
//      System.out.println("������Կ��"+ keyValue );
        String passwordEnc = aes.encrypt(context);      
        String passwordDec = aes.decrypt(passwordEnc);            
        System.out.println("ԭ�������� : " + context);  
        System.out.println("���ܺ������ : " + passwordEnc);  
        System.out.println("���ܺ��ԭ���� : " + passwordDec);  
    }  
}  