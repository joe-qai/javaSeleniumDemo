package com.java.interfaces;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/*
 *
 * @ClassName:Demo3.java
 * @author   : Administrator
 * @date     : 2019年3月26日 下午4:43:23
 * 
 */
public class Demo {

	@SuppressWarnings({ "rawtypes", "unchecked", "unused" })
	public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
		// 多态，同样的对象有两种类型，继承或是实现的关系
		InterfaceDemo1 myInterface = new ImplementDemo();
		ImplementDemo myIneterface2 = new ImplementDemo();
		myInterface.show1("interface接口类型(也可以是实现接口的类)  变量名=new 实现接口的类");
		myIneterface2.show4("str");

		Class clazz = myIneterface2.getClass();
		System.out.println(clazz);

		Class clazzz = ImplementDemo.class;
		System.out.println(clazzz);

		Class clazza = Class.forName("com.java.interfaces.ImplementDemo");
		System.out.println(clazza);

		Method[] method = clazza.getDeclaredMethods();
		for (Method m : method) {
			System.out.println("类方法："+m.toString());
		}

		Field[] field = clazza.getDeclaredFields();
		for (Field f : field) {
			System.out.println("成员属性：" + f.getName());
		}

		Constructor[] constructor = clazz.getDeclaredConstructors();
		for (Constructor c : constructor) {
			System.out.println(c.toString());
		}
		
		ImplementDemo imp=(ImplementDemo) clazz.newInstance();
		//获取构造方法并创建对象
		 Constructor c=clazz.getDeclaredConstructor(char.class);
		 
		 ImplementDemo imp1=(ImplementDemo) c.newInstance("张山");
	}
}
