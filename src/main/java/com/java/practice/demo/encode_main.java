package com.java.practice.demo;

import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;


// 加密。字符串无需排序后加�?
public class encode_main
{
  private static final Charset CHARSET = Charset.forName("UTF-8");
  
  public static String sort_str(String meta, String mel)
    throws Exception
  {
    if ((meta == null) || (meta.length() == 0)) {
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
      mel);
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
    StringBuilder rs = new StringBuilder(meta.length() + 2);
    for (Iterator<String> it = keys.iterator(); it.hasNext();)
    {
      ky = (String)it.next();
      rs.append(mel).append(ky).append("=").append((String)vals.get(ky));
      ky = null;
    }
    String str = rs.toString();
    return str.substring(1);
  }
  
  private static boolean isEmpty(String ori)
  {
    return (ori == null) || (ori.trim().length() == 0);
  }
  
  public static String encode(String meta, String merKey, String encode_type)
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
    if (encode_type.compareToIgnoreCase("MD5HEX") == 0)
    {
      String plain = rs.append("&").append(Sign_category.md5Hex(merKey.getBytes(CHARSET)))
        .substring(1);
      return Sign_category.md5Hex(plain.getBytes(CHARSET));
    }
    if (encode_type.compareToIgnoreCase("MD5") == 0)
    {
      rs.append("&key=");
//      System.out.println("\n\n�������Ӵ�" + rs.substring(1) + merKey + "  ::END");
      return Sign_category.md5Sign(rs.substring(1), merKey);
    }
    if (encode_type.compareToIgnoreCase("SHA1ToHex") == 0)
    {
      String str = rs.substring(1) + merKey;
      
      return Sign_category.SHA1ToHex(str);
    }
    if (encode_type.compareToIgnoreCase("SHA1") == 0)
    {
      String str = rs.substring(1) + merKey;
//      System.out.println("\n\n�������Ӵ�" + rs.substring(1) + merKey);
      return Sign_category.SHA1(str);
    }
    if (encode_type.compareToIgnoreCase("HmacSHA1") == 0)
    {
      String str = rs.substring(1);
//      System.out.println("\n\n�������Ӵ�" + rs.substring(1) + merKey);
      return Sign_category.getSignature(str, merKey);
    }
    return null;
  }
  
  public static String getkey(int partner_no)
    throws Exception
  {
    if (partner_no == 10002) {
      return "495256cf3723b9087bca1f83018814a7";
    }
    if (partner_no == 10003) {
      return "495256cf3723b9087bca1f83018814a7";
    }
    if (partner_no == 10004) {
      return "495256cf3723b9087bca1f830188";
    }
    if (partner_no == 20001) {
      return "495256cf3723b9087bca1f83018814a7";
    }
    if (partner_no == 20002) {
      return "29f4dd8c0ebb886e20a1309e9d68a7ed";
    }
    return "-1";
  }
  
  public static String abip_to_inferce(String url)
  {
    String tmp = url.substring(url.indexOf('/') + 2, url.length());
    tmp = tmp.substring(tmp.indexOf('/'), tmp.length());
    return tmp;
  }
  
  public static String test(String test)
  {
    return test + "  --ok";
  }
  
  public static void main(String[] args) throws Exception {
// ���Լ��ܷ���
	  String newstr=new String("accountType=1&buyerMobile=13266515119&bankCode=abc&buyerName=����&buyerPayAccount=6228481200290317812&buyerUin=b476a382-9201-4e40-9ef5-8245f7a511b3&failUrl=https://w.qguanzi.com/borrower/user/bank_fail.html?type=1&fourElementFlag=true&idType=0&identityCard=450803198510155831&inputCharset=UTF-8&partnerId=30004&roleType=2&signType=md5&successUrl=https://w.qguanzi.com/borrower/user/bank_suc.html?type=1");
	  System.out.println(encode(newstr, "495256cf3723b9087bca1f83018814a7", "sha1"));
	  System.exit(0);
  }
}
