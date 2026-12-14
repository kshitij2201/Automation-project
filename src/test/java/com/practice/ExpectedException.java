package com.practice;

import org.testng.annotations.Test;

public class ExpectedException {
 @Test(expectedExceptions = ArithmeticException.class)
 void test() {
	 int a= 1;
	 int b = 0;
	 System.out.println(a/b);
 }
}
