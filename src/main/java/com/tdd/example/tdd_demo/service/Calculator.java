package com.tdd.example.tdd_demo.service;

import com.tdd.example.tdd_demo.exceptions.NegativeNumbersException;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    public int add2(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // To handle -ve numbers.
        boolean hasNegatives = Pattern.compile("-\\d+").matcher(input).find();
        if (hasNegatives){
            List<Integer> negatives = new ArrayList<>();
            Matcher matcher = Pattern.compile("-(\\d+)").matcher(input);
            while (matcher.find()) {
                negatives.add(Integer.parseInt(matcher.group()));
            }
            System.out.println("negative numbers :"+ negatives);
            throw new NegativeNumbersException("negative numbers not allowed "+ negatives);
        }

        String numbers = input;
        String delimiterRegex = "[,\n]"; // default delimiters: comma or newline

        // Detect custom delimiter definition at start: //[delimiter]\n
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\n");

            if (newlineIndex == -1) {
                throw new IllegalArgumentException("Invalid input format: missing newline after delimiter definition.");
            }

            String customDelimiter = input.substring(2, newlineIndex);
            numbers = input.substring(newlineIndex + 1);

            // Include both custom and default delimiters
            delimiterRegex = Pattern.quote(customDelimiter) + "|[,\n]";
        }

        // Split numbers by delimiter regex
        String[] parts = numbers.split(delimiterRegex);
        int sum = 0;

        for (String part : parts) {
            part = part.trim();

            if (!part.isEmpty()) {
                if(Integer.parseInt(part) < 0)
                    throw new NegativeNumbersException("Negative numbers are not allowed for addition");
                sum += Integer.parseInt(part);
            }
        }

        return sum;
    }

/*
    public int add(String numbers){
        //String is empty:
        if(null == numbers || numbers.isEmpty())
            return 0;
        else{
            String[] split = numbers.split("[,\\n]");//handle both comma and \n
            // input param has only one value
            if(split.length == 1){
                return Integer.valueOf(split[0]);
            }
            else{
                // input param has more than one value.
                int sum = 0;
                //split = numbers.split(",");
                for(int val=0; val < split.length; val++){
                    sum += Integer.valueOf(split[val]);
                }
                return sum;
            }
        }
        //return 0;
    }*/
}
