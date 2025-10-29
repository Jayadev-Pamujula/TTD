package com.tdd.example.tdd_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//@SpringBootApplication
public class TddDemoApplication {

	public static void main(String[] args) {
		//SpringApplication.run(TddDemoApplication.class, args);

		/*String s = "-1";
		int val = Integer.parseInt(s);
		System.out.println(val);

		String input = "//;\n1;2,-1";
		boolean hasNegatives = Pattern.compile("-\\d+").matcher(input).find();
		System.out.println(hasNegatives ? "Contains negatives" : "No negatives");

		List<Integer> negatives = new ArrayList<>();
		Matcher matcher = Pattern.compile("-(\\d+)").matcher(input);
		while (matcher.find()) {
			negatives.add(Integer.parseInt(matcher.group()));
		}
		System.out.println("negative numbers :"+ negatives);*/
	}

}
