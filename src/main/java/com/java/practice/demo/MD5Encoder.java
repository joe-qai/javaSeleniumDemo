package com.java.practice.demo;

import java.security.MessageDigest;

/**
 * 
 * TODO: MD5值加密
 *
 * @author Joe-Tester
 * @time 2021年3月28日
 * @file MD5Encoder.java
 */
public class MD5Encoder {

	/**
	 * 
	 * @param s
	 * @param charset
	 * @return
	 */
	public static String MD5Encoder(String s, String charset) {
		try {
			byte[] btInput = s.getBytes(charset);
			MessageDigest mdInst = MessageDigest.getInstance("MD5");
			mdInst.update(btInput);
			byte[] md = mdInst.digest();
			StringBuffer sb = new StringBuffer();
			for (int i = 0; i < md.length; i++) {
				int val = md[i] & 0xFF;
				if (val < 16) {
					sb.append("0");
				}
				sb.append(Integer.toHexString(val));
			}
			return sb.toString();
		} catch (Exception e) {
		}
		return null;
	}

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		MD5Encoder MD5 = new MD5Encoder();
		String ss1 = MD5
				.MD5Encoder(
						"amount=10000&bisName=reCharge&bisType=9&charset=UTF-8&partnerId=30003&partnerTradeNo=3d540911-2re5-476c-bcbf-4b25814de62b&userId=4d540914-2ce5-476c-bcbf-4b25804de62b&remark=&key=495256cf3723b9087bca1f83018814a7",
						"UTF-8");
		System.out.println(ss1);

	}
}
