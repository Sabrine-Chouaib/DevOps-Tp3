package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MultiplicationTest {
    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals("4.0", service.multiplication(2, 2));
        assertEquals("200.0", service.multiplication(200, 1));
    }

}
