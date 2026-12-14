package com.practice;

import org.testng.annotations.Test;

public class InvocationCount {
 @Test(invocationCount = 5,priority = 2)
 void practice() {
	 System.out.println("run this ");
 }
 @Test(timeOut = 3000,priority = 1)
 void practice1() throws InterruptedException {
	 System.out.println("run this methodand practice 1");
	 Thread.sleep(6000);
 }
}
