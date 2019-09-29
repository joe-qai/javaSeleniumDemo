package com.java.practice.demo;

import java.io.PrintStream;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.StringTokenizer;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Hex;


public final class Sign_category
{
  private static final Charset CHARSET = Charset.forName("UTF-8");
  private static final String HEX_CHARS = "0123456789abcdef";
  private static final String MAC_NAME = "HmacSHA1";
  private static final String ENCODING = "UTF-8";
  
  /**
   * 封装加密方法
   * @param meta
   * @param merKey
   * @return
   * @throws Exception
   */
  public static String sign(StringBuilder meta, String merKey)
    throws Exception
  {
    if ((meta == null) || (meta.length() == 0) || (isEmpty(merKey))) {
      return null;
    }
    String item = null;
    String key = null;
    String val = null;
    int pos = -1;
    List<String> keys = new ArrayList();
    Map<String, String> vals = new HashMap(30);
    StringTokenizer token = new StringTokenizer(
      meta.charAt(0) == '&' ? meta.substring(1) : meta.toString(), 
      "&");
    while (token.hasMoreTokens())
    {
      item = token.nextToken();
      System.out.println(item);
      pos = item.indexOf('=');
      if (pos != -1)
      {
        key = item.substring(0, pos);
        if ((!"sign".equals(key)) && (!"signType".equals(key)))
        {
          val = item.substring(pos + 1);
          if (!isEmpty(val))
          {
            keys.add(key);
            vals.put(key, val);
            key = null;
            val = null;
          }
        }
      }
    }
    if (keys.size() == 0)
    {
      System.out.println("2");
      return null;
    }
    Collections.sort(keys);
    String ky = null;
    StringBuilder rs = new StringBuilder(meta.length() + merKey.length() + 
      2);
    for (Iterator<String> it = keys.iterator(); it.hasNext();)
    {
      ky = (String)it.next();
      rs.append("&").append(ky).append("=").append((String)vals.get(ky));
      ky = null;
    }
    String plain = rs.append("&").append(md5Hex(merKey.getBytes(CHARSET)))
      .substring(1);
    return md5Hex(plain.getBytes(CHARSET));
  }
  
  private static boolean isEmpty(String ori)
  {
    return (ori == null) || (ori.trim().length() == 0);
  }
  
  public static String md5Hex(byte[] data)
    throws Exception
  {
    byte[] by = MessageDigest.getInstance("MD5").digest(data);
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < by.length; i++)
    {
      sb.append("0123456789abcdef".charAt(by[i] >>> 4 & 0xF));
      sb.append("0123456789abcdef".charAt(by[i] & 0xF));
    }
    return sb.toString();
  }
  
  public static String SHA1(String decript)
  {
    try
    {
      MessageDigest digest = MessageDigest.getInstance("SHA-1");
      digest.update(decript.getBytes("UTF-8"));
      byte[] messageDigest = digest.digest();
      
      StringBuffer hexString = new StringBuffer();
      for (int i = 0; i < messageDigest.length; i++)
      {
        String shaHex = Integer.toHexString(messageDigest[i] & 0xFF);
        if (shaHex.length() < 2) {
          hexString.append(0);
        }
        hexString.append(shaHex);
      }
      return hexString.toString();
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    return "";
  }
  
  public static String SHA1ToHex(String decript)
  {
    try
    {
      MessageDigest digest = MessageDigest.getInstance("SHA-1");
      digest.update(decript.getBytes());
      byte[] messageDigest = digest.digest();
      
      StringBuffer hexString = new StringBuffer();
      for (int i = 0; i < messageDigest.length; i++)
      {
        String shaHex = Integer.toHexString(messageDigest[i] & 0xFF);
        if (shaHex.length() < 2) {
          hexString.append(0);
        }
        hexString.append(shaHex);
      }
      return hexString.toString();
    }
    catch (NoSuchAlgorithmException e)
    {
      e.printStackTrace();
    }
    return "";
  }
  
  public static String md5(String str, String charset)
  {
    try
    {
      MessageDigest md = MessageDigest.getInstance("MD5");
      md.update(str.getBytes(charset));
      byte[] b = md.digest();
      
      StringBuffer buf = new StringBuffer("");
      for (int offset = 0; offset < b.length; offset++)
      {
        int i = b[offset];
        if (i < 0) {
          i += 256;
        }
        if (i < 16) {
          buf.append("0");
        }
        buf.append(Integer.toHexString(i));
      }
      str = buf.toString();
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    return str;
  }
  
  public static String md5(String str)
  {
    try
    {
      MessageDigest md = MessageDigest.getInstance("MD5");
      md.update(str.getBytes());
      byte[] b = md.digest();
      
      StringBuffer buf = new StringBuffer("");
      for (int offset = 0; offset < b.length; offset++)
      {
        int i = b[offset];
        if (i < 0) {
          i += 256;
        }
        if (i < 16) {
          buf.append("0");
        }
        buf.append(Integer.toHexString(i));
      }
      str = buf.toString();
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    return str;
  }
  
  public static String md5Sign(String content, String signkey)
  {
    String content4Sign = content + signkey;
    
    return md5(content4Sign);
  }
  
  public static String getSignature(byte[] data, byte[] key)
    throws InvalidKeyException, NoSuchAlgorithmException
  {
    SecretKeySpec signingKey = new SecretKeySpec(key, "HmacSHA1");
    Mac mac = Mac.getInstance("HmacSHA1");
    mac.init(signingKey);
    byte[] rawHmac = mac.doFinal(data);
    return new String(new Hex().encode(rawHmac));
  }
  
  public static String getSignature(String data, String key)
  {
    try
    {
      return getSignature(data.getBytes("UTF-8"), key.getBytes("UTF-8"));
    }
    catch (Exception e) {}
    return null;
  }
  
  public static String getURLString(TreeMap<String, String> map)
  {
    boolean isFisrt = true;
    StringBuffer sb = new StringBuffer();
    for (Map.Entry<String, String> entry : map.entrySet())
    {
      if (!isFisrt) {
        sb.append("&");
      } else {
        isFisrt = false;
      }
      sb.append((String)entry.getKey());
      sb.append("=");
      sb.append((String)entry.getValue());
    }
    return sb.toString();
  }
  
  public static void main(String[] args){
	  
	  Sign_category sign=new Sign_category();
	  
	  String str="creater=system&clientIp=127.0.0.1&appVersion=2.0.0&answer=4&answerType=1&createTime=Sat Mar 31 11:34:17 CST 2018&id=66789&level=4&score=0&source=wap&updateTime=Sat Mar 31 11:34:17 CST 2018&updater=system&userId=23e6f93b-f800-4b62-97e5-0006bae1722d";
	  
	  System.out.println(sign.getSignature(str, "str"));
	  
	  System.out.println(sign.md5(str));
	  
	  System.out.println(sign.md5(str, "utf-8"));
	  
	  System.out.println(sign.SHA1(str));

  }
}
