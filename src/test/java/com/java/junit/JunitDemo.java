package com.java.junit;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

/*
 *
 * @ClassName:JunitDemo.java
 * @author   : Administrator
 * @date     : 2019年4月2日 下午9:53:50
 * 
 */
public class JunitDemo {

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		System.out.println("******@BeforeClass会在所有方法执行之前执行一次********\n");

	}

	@AfterTest
	void set_after() {
		System.out.println("******@AfterTest会在@AfterClass方法执行之后执行一次********\n");
	}

	@BeforeTest
	void tear_before() {
		System.out
				.println("******@BeforeTest会在@BeforeClass方法执行之前执行一次********\n");
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
		System.out.println("******@AfterClass会在所有方法执行之后执行一次********\n");

	}

	@BeforeMethod
	public void setUp() throws Exception {
		System.out.println("******@BeforeMethod会在每一个@Test测试用例之前执行一次********\n");

	}

	@AfterMethod
	public void tearDown() throws Exception {
		System.out.println("******@AfterMehtod会在每一个@Test测试用例之后执行一次********\n");

	}

	@Test
	public void test1() {
		System.out.println("我是test1\n");
	}

	@Test
	public void test2() {
		System.out.println("我是test2\n");
	}
}
