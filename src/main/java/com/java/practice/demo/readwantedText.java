package com.java.practice.demo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


/***
 * 
 * TODO:测试读取要读取的行
 *
 * @author Joe-Tester
 * @time 2021年3月28日
 * @file readwantedText.java
 */
public class readwantedText{


    private static String getMatchLine(String txtPath, String idNum) {
        String result = null;
        try {
            FileReader fr = new FileReader(new File("C:\\Users\\Administrator\\test.txt"));
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                if (line.contains("")) {
                    result = line;
                    break;
                } else {
                    line = br.readLine();
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }
    
public static void main(String[] args) throws IOException {	
	
	//读取一个文本的字符流
	BufferedReader in = new BufferedReader(new FileReader("C:\\Users\\Administrator\\test.txt"));
	String line = "";
	//定义一个空字符串来接受读到的字符串
	String str="";
	//循环把读取到的字符赋给str
	while((line = in.readLine()) != null)
	{
	str+=line;
	}
	System.out.println("str="+str);
	
	//判断str中是否有EFG子串，为true则说明有。进去if语句
	if(str.contains("签约协议号:")){
	System.out.println("yes!");
	}
	else{
		System.out.println("no!");
	}
	
	/*
    String idNum = "15";
    String txtPath = "C:\\Users\\Administrator\\test.txt";
    String result = getMatchLine(txtPath, idNum);
    if (result == null) {
        System.out.println("不存在身份证号为" + idNum + "的信息。");
    } else {
        System.out.println("查询成功，身份证号为" + idNum + "的信息如下：");
        System.out.println(result);
    }
	*/
}
}