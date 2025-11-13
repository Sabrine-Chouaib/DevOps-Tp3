package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DivisionTest {
    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals("3.0", service.division(30, 10));
    }

}
