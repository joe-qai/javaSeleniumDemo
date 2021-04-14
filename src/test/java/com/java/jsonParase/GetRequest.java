package com.java.jsonParase;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.log4j.Logger;
import org.testng.annotations.Test;

import com.alibaba.fastjson.JSON;
import com.java.httpClient.RestClient;
import com.java.practice.demo.AppendFile;

public class GetRequest {

	static RestClient restClient;
	static AppendFile addFile;
	final static Logger logger = Logger.getLogger(GetRequest.class);

	@SuppressWarnings("rawtypes")
	public static void getApiInfo() {
		String res = RestClient
				.sendGet3("http://192.168.2.58:9100/v2/api-docs");
		Map maps = (Map) JSON.parse(res);
		addFile = new AppendFile();
		logger.info("这个是用JSON类来解析JSON字符串!!!");

		String basepath = maps.get("basePath").toString();
		String host = maps.get("host").toString();

		for (Object map : maps.entrySet()) {

			if (((Map.Entry) map).getKey().toString().equals("paths")) {

				Map mps = (Map) JSON.parse(((Map.Entry) map).getValue()
						.toString());

				for (Object mp : mps.entrySet()) {

					String uri = ((Map.Entry) mp).getKey().toString()
							.replace("{", "$").replace("}", "");
					String reqUrl = host + basepath + uri;
					logger.info("获取接口的请求url：http://" + reqUrl);

					Map mps1 = (Map) JSON.parse(((Map.Entry) mp).getValue()
							.toString());

					for (Object mp1 : mps1.entrySet()) {
						logger.info("获取接口的请求method："
								+ ((Map.Entry) mp1).getKey());
						String method = ((Map.Entry) mp1).getKey().toString();

						try {
							addFile.appendFile("D:/test.csv", "http://"
									+ reqUrl + ',' + method);
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				}
			}
		}
	}

	@SuppressWarnings("rawtypes")
	@Test
	public static void getApiParams() {

		// 请求接口文档地址，获取接口返回报文，详情包括：host+path+uri+method+params
		String res = RestClient
				.sendGet3("http://192.168.2.58:9100/v2/api-docs");
		// Map集合接收并强制转换字符串对象为Map
		Map maps = (Map) JSON.parse(res);
		// Map创建一个hash对象，准备使用put方法接收key：value的值
		// map接口创建应用实现对象
		Map<String, String> kv = new HashMap<String, String>();
		logger.info("这个是用JSON类来解析JSON字符串!!!");

		// 遍历json数据的key和value
		for (Object map : maps.entrySet()) {
			// 有目的的只一级对象
			if (((Entry) map).getKey().toString().equals("definitions")) {
				// 那么它的value又需要重新解析
				Map mps = (Map) ((Entry) map).getValue();
				// 重新遍历下一级的kv
				for (Object mp : mps.entrySet()) {

					Map mps1 = (Map) ((Entry) mp).getValue();

					for (Object mp1 : mps1.entrySet()) {

						if (((Entry) mp1).getKey().toString()
								.equals("properties")
								&& !((Entry) mp).getKey().toString()
										.contains("响应")) {

							Map mps2 = (Map) ((Entry) mp1).getValue();
							for (Object mp3 : mps2.entrySet()) {
								kv.put((String) ((Entry) mp3).getKey(), "");
								logger.info(kv);
							}
						}
					}
				}
			}
		}
	}
}