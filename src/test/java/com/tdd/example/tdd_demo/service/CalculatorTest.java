package com.tdd.example.tdd_demo.service;

import com.tdd.example.tdd_demo.exceptions.NegativeNumbersException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class CalculatorTest {

    @InjectMocks
    Calculator calculator;

    /**
     * testAddNegativeNumbers method is used to test
     */
    @Test
    public void testAddNegativeNumbers(){
        String input = "//;\n1;2,-1,-2,-1000";
        assertThrows(NegativeNumbersException.class, () -> calculator.add2(input));
        String input2 = "//;\n1;2,-10";
        assertThrows(NegativeNumbersException.class, () -> calculator.add2(input2));
    }


    @ParameterizedTest
    @MethodSource("userDataProvider")
    public void addParam(String params, int expected){
        int res = calculator.add2(params);
        Assertions.assertThat(res)
                .as("Checking add(%s)", params)
                .isEqualTo(expected);
    }


    /**
     * Separate method that supplies parameters.
     *
     * @return
     */
    static Stream<Arguments> userDataProvider() {
        return Stream.of(
                org.junit.jupiter.params.provider.Arguments.of("", 0),
                org.junit.jupiter.params.provider.Arguments.of("2", 2),
                org.junit.jupiter.params.provider.Arguments.of("1,5", 6),
                org.junit.jupiter.params.provider.Arguments.of("1,5,4,10,30,2,7,1,9,5,6", 80),
                org.junit.jupiter.params.provider.Arguments.of("1\n2,3", 6),
                org.junit.jupiter.params.provider.Arguments.of("10,20\n30", 60),
                org.junit.jupiter.params.provider.Arguments.of("//;\n1;2", 3),
                org.junit.jupiter.params.provider.Arguments.of("//;\n1\n\n2;\n\n 5 ", 8)
        );
    }

}
