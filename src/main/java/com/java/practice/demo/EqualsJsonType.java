package com.java.practice.demo;


import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * 
 * TODO:解析json对象的方法
 * 
 *
 * @author Joe-Tester
 * @time 2021年3月28日
 * @file EqualsJsonType.java
 */
public class EqualsJsonType
{
  private static String log1;
  private String message;
  private static Logger log = LoggerFactory.getLogger(EqualsJsonType.class);
  
  public EqualsJsonType()
  {
    System.out.println("<<======================== TestInit! ========================>>");
  }
  
  private String fatherName = "";
  
  private String equalsJsonType(JSONObject standardJson, JSONObject responseJson) throws Exception
  {
    String err_message = "";
    @SuppressWarnings("rawtypes")
	Iterator it = standardJson.keys();
    while (it.hasNext())
    {
      String key = (String)it.next();
      String thisKeyType = standardJson.get(key).getClass().getName();
      if (!responseJson.has(key))
      {
        log1 = "------ExistError : " + this.fatherName + key + " Not found.";
        err_message = err_message + "\n" + log1;
      }
      else if (standardJson.isNull(key))
      {
        if (!responseJson.isNull(key))
        {
          log1 = "------Type Error : " + this.fatherName + key + " should be NULL!";
          err_message = err_message + "\n" + log1;
        }
      }
      else
      {
        String respKeyType = responseJson.get(key).getClass().getName();
        if (respKeyType.equals(thisKeyType))
        {
          if (thisKeyType.equals("org.json.JSONObject"))
          {
            this.fatherName = (this.fatherName + key + "->");
            err_message = err_message + equalsJsonType(standardJson.getJSONObject(key), responseJson.getJSONObject(key));
            this.fatherName = this.fatherName.replace(key + "->", "");
          }
          else if (thisKeyType.equals("org.json.JSONArray"))
          {
            if (respKeyType.equals("org.json.JSONArray"))
            {
              JSONArray array1 = standardJson.getJSONArray(key);
              JSONArray array2 = responseJson.getJSONArray(key);
              JSONObject standardObject = array1.getJSONObject(0);
              String err_message1 = "";
              this.fatherName = (this.fatherName + key + "->");
              for (int i = 0; i < array2.length(); i++)
              {
                String result = equalsJsonType(standardObject, array2.getJSONObject(i));
                if (!result.equals("")) {
                  err_message1 = err_message1 + result + "��Index=" + i + ")";
                }
              }
              this.fatherName = this.fatherName.replace(key + "->", "");
              if (!err_message1.equals("")) {
                err_message = err_message + "\n------ArrayError : " + this.fatherName + key + err_message1 + "\n";
              }
            }
            else
            {
              String log1 = "------Type Error : " + this.fatherName + key + " is " + respKeyType + " (should be " + thisKeyType + ")";
              err_message = err_message + "\n" + log1;
            }
          }
        }
        else
        {
          String log1 = "------Type Error : " + this.fatherName + key + " is " + respKeyType + " (should be " + thisKeyType + ")";
          err_message = err_message + "\n" + log1;
        }
      }
    }
    return err_message;
  }
  
  public Boolean respTypeAssertion(String standardData, String resData) throws Exception
  {
    JSONObject standardJson = new JSONObject(standardData);
    JSONObject jo = new JSONObject(resData);
    JSONObject responseJson = jo.getJSONObject("data");
    this.message = equalsJsonType(standardJson, responseJson);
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
}