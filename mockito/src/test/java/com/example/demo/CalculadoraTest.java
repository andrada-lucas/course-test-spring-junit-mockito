package com.example.demo;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class CalculadoraTest {

	@Mock
	CalculadoraGoogle calculadoraGoogle;

	@InjectMocks
	Calculadora calculadora;

	@Before
	public void init() {
		MockitoAnnotations.initMocks(this);

		when(calculadoraGoogle.sumar(5, 5)).thenReturn(10);
	}

	@Test
	public void sumaTest() {
		assertEquals(10, calculadora.suma(5, 5));
	}

}
