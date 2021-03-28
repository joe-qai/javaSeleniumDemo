package com.java.practice.demo;


import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * 
 * TODO: 解析json对象的方法
 *
 * @author Joe-Tester
 * @time 2021年3月28日
 * @file EqualsJsonValue.java
 */
public class EqualsJsonValue
{
  private static String log1;
  private String message;
  private static Logger log = LoggerFactory.getLogger(EqualsJsonType.class);
  
  public EqualsJsonValue()
  {
    System.out.println("<<======================== TestInit! ========================>>");
  }
  
  private String fatherName = "";
  
  @SuppressWarnings("rawtypes")
private String equalsJsonValue(JSONObject standardJson, JSONObject responseJson) throws Exception  {
    String err_message = "";
    Iterator it = standardJson.keys();
    while (it.hasNext())
    {
      String key = (String)it.next();
      if (!responseJson.has(key))
      {
        log1 = "------ExistError: " + this.fatherName + key + " Not found.";
        err_message = err_message + "\n" + log1;
      }
      else if (standardJson.isNull(key))
      {
        if (!responseJson.isNull(key))
        {
          String respKeyValue = responseJson.get(key).toString();
          log1 = "------ValueError : " + this.fatherName + key + " is " + respKeyValue + " (should be NULL!)";
          err_message = err_message + "\n" + log1;
        }
      }
      else if (responseJson.isNull(key))
      {
        String thisKeyValue = standardJson.get(key).toString();
        log1 = "------ValueError : " + this.fatherName + key + " is NULL" + " (should be " + thisKeyValue + ")";
        err_message = err_message + "\n" + log1;
      }
      else
      {
        String respKeyValue = responseJson.get(key).toString();
        String thisKeyValue = standardJson.get(key).toString();
        if (!respKeyValue.equals(thisKeyValue))
        {
          String thisKeyType = standardJson.get(key).getClass().getName();
          String respKeyType = responseJson.get(key).getClass().getName();
          if (thisKeyType.equals("org.json.JSONObject"))
          {
            if (respKeyType.equals("org.json.JSONObject"))
            {
              this.fatherName = (this.fatherName + key + "->");
              err_message = err_message + equalsJsonValue(standardJson.getJSONObject(key), responseJson.getJSONObject(key));
              this.fatherName = this.fatherName.replace(key + "->", "");
            }
            else
            {
              String log1 = "------ValueError : " + this.fatherName + key + " is " + respKeyValue + " (should be " + thisKeyValue + ")";
              err_message = err_message + "\n" + log1;
            }
          }
          else if (thisKeyType.equals("org.json.JSONArray"))
          {
            if (respKeyType.equals("org.json.JSONArray"))
            {
              String err_message1 = arrayCompare(thisKeyValue, respKeyValue);
              if (!err_message1.equals("")) {
                err_message = err_message + "\n------ArrayError : " + this.fatherName + key + "\n" + err_message1;
              }
            }
            else
            {
              String log1 = "------ValueError : " + this.fatherName + key + " is " + respKeyValue + " (should be " + thisKeyValue + ")";
              err_message = err_message + "\n" + log1;
            }
          }
          else
          {
            String log1 = "------ValueError : " + this.fatherName + key + " is " + respKeyValue + " (should be " + thisKeyValue + ")";
            err_message = err_message + "\n" + log1;
          }
        }
      }
    }
    return err_message;
  }
  
  public Boolean respValueAssertion(String standardData, String resData) throws Exception
  {
    JSONObject standardJson = new JSONObject(standardData);
    JSONObject jo = new JSONObject(resData);
    JSONObject responseJson = jo.getJSONObject("data");
    this.message = equalsJsonValue(standardJson, responseJson);
    log.info(this.message);
    if (this.message.replaceAll(" ", "").equals("")) {
      return Boolean.valueOf(true);
    }
    return Boolean.valueOf(false);
  }
  
  public String getMessage()
  {
    return this.message;
  }
  
  public void setMessage(String message)
  {
    this.message = message;
  }
  
  public String arrayCompare(String string1, String string2) throws Exception
  {
    JSONArray array1 = new JSONArray(string1);
    JSONArray array2 = new JSONArray(string2);
    String result = "";
    int i = 0;
    int j = 0;
    for (; i < array1.length(); i++)
    {
      JSONObject object1 = (JSONObject)array1.get(i);
      for (; j < array2.length(); j++) {
        if (array2.get(j) != "hasMatched")
        {
          String itemExist = equalsJsonValue(object1, (JSONObject)array2.get(j));
          if (itemExist.replaceAll(" ", "").equals(""))
          {
            array2.put(j, "hasMatched");
            break;
          }
        }
      }
      if (j == array2.length()) {
        result = result + "---------------- " + object1.toString() + " Not found.\n";
      }
    }
    for (j = 0; j < array2.length(); j++)
    {
      String item = array2.get(j).toString();
      if (!item.equals("hasMatched")) {
        result = result + "---------------- " + item + " Unnecessary.��Index=" + j + ")";
      }
      if (j == array2.length() - 2) {
        result = result + "\n";
      }
    }
    return result;
  }
  
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

	    String standardData = "{'code':0,'data':{'invoiceInfo':{},'orderInfo':{'createDate':'2017-01-12 15:41:32','id':'148420689278793'},'payMoney':'999.00','products':[{'s':1,'m':'hello'},{'s':2,'m':'hello2'},{'s':3,'m':'hello3'},{'s':2,'m':'hello2'}],'arrayJson':[{'a':1,'b':{'b1':'ok','b2':1},'c':1},{'a':2,'b':{'b1':'ok','b2':6},'c':1}],'remark':'?','status':1,'statusDescription':'��������','userInfo':{'address':'ddfsfdsfdsfdsdsffds','name':'fudali','phone':'15182996991'}}}";
	    String resData = "{'code':0,'data':{'invoiceInfo':{},'orderInfo':{'createDate':'2017-01-12 15:41:32','id':'148420689278793'},'payMoney':'999.00','products':[{'s':1,'m':'hello'},{'s':2,'m':'hello2'},{'s':3,'m':'hello3'},{'s':2,'m':'hello2'}],'arrayJson':[{'a':1,'b':{'b1':'ok','b2':1},'c':1},{'a':2,'b':{'b1':'ok','b2':6},'c':1}],'remark':'?','status':1,'statusDescription':'��������','userInfo':{'address':'ddfsfdsfdsfdsdsffds','name':'fudali','phone':'15182996991'}}}";
	    
	    EqualsJsonType eqType = new EqualsJsonType();
	    
	    boolean result = eqType.respTypeAssertion(standardData, resData).booleanValue();
	    System.out.println(result);
	    
	    EqualsJsonValue eqValue = new EqualsJsonValue();
	    
	    boolean result2 = eqValue.respValueAssertion(standardData, resData).booleanValue();
	    System.out.println(result2);
	    
	}
	
}