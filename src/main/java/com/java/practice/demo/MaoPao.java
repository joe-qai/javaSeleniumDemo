package com.java.practice.demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


/**
 * 
 * TODO:测试冒泡方法
 *
 * @author Joe-Tester
 * @time 2021年3月28日
 * @file MaoPao.java
 */
public class MaoPao {

	public static int[] ascSort(int[] param) {

		int in, out;

		int temp = 0;

		for (out = param.length; out > 0; out--) {

			for (in = 0; in < out - 1; in++) {

				if (param[in] > param[in + 1]) {

					temp = param[in];

					param[in] = param[in + 1];

					param[in + 1] = temp;

				}
			}
		}

		return param;

	}

	public static int[] descSort(int[] param) {

		int in, out;

		int temp = 0;

		for (out = 0; out < param.length; out++) {

			for (in = param.length - 1; in > out; in--) {

				if (param[in] > param[in - 1]) {

					temp = param[in];

					param[in] = param[in - 1];

					param[in - 1] = temp;

				}

			}

		}

		return param;

	}

	   public void testSort() {
	        ArrayList<String> arl = new ArrayList<String>();
	        arl.add("D");
	        arl.add("a");
	        arl.add("E");
	        arl.add("f");
	        arl.add("C");
	        arl.add("东海湾");
	        arl.add("傲来");
	        arl.add("东海湾-岩洞");
	        arl.add("傲来药店");
	        arl.add("北京");
	        arl.add("上海");
	        arl.add("湖南");
	        arl.add("河南");
	        arl.add("河北");

	        Collections.sort(arl, new Comparator<String>() {

	            public int compare(String o1, String o2) {
	                try {
	                    // 取得比较对象的汉字编码，并将其转换成字符串
	                    String s1 = new String(o1.toString().getBytes("GB2312"), "ISO-8859-1");
	                    String s2 = new String(o2.toString().getBytes("GB2312"), "ISO-8859-1");
	                    // 运用String类的 compareTo（）方法对两对象进行比较
	                    return s1.compareTo(s2);
	                } catch (Exception e) {
	                    e.printStackTrace();
	                }
	                return 0;
	            }
	        });// 根据元素的自然顺序 对指定列表按升序进行排序。

	        for (int i = 0; i < arl.size(); i++) {
	            System.out.println(arl.get(i));

	        }
	    }
	   
	public static void main(String[] args) {

	   	MaoPao d=new MaoPao();
    	d.testSort();
    	
		int[] param = { 1, 2, 7, 5 };

		param = ascSort(param);

		System.out.print("升序结果为：");

		for (int i = 0; i < param.length; i++) {

			System.out.print(param[i]);

		}

		System.out.println("");

		param = descSort(param);

		System.out.print("降序结果为：");

		for (int i = 0; i < param.length; i++) {

			System.out.print(param[i]);

		}

	}

}
