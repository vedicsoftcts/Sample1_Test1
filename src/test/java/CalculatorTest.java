package test.java;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import main.java.Calculator;

class CalculatorTest {

	@Test
	void testAdd() {
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2, 3));
    }
	@Test
	void testDivide() {
	    Calculator calc = new Calculator();
	    assertEquals(2, calc.divide(6, 3));
	}

	@Test
	void testDivideByZero() {
	    Calculator calc = new Calculator();

	    assertThrows(IllegalArgumentException.class, () -> {
	        calc.divide(5, 0);
	    });
	}
}
