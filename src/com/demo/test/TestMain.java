package com.demo.test;

import java.util.Scanner;

import com.demo.service.Service;
import com.demo.service.ServiceImpl;

public class TestMain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int factory=sc.nextInt();
		Service ss=new ServiceImpl(factory);

	}

}
