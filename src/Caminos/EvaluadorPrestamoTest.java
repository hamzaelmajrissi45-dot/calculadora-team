package Caminos;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EvaluadorPrestamoTest {
	
	private EvaluadorPrestamo es;

	@BeforeEach
	void setUp()  {
	 es =new EvaluadorPrestamo();
		
	}

	@Test
	void c1() {
		es.calcularInteres(-1, false, false);
		
	}
	@Test
	void c2() {
		es.calcularInteres(10, false, false);
	
	}
	@Test
	void c3() {
		es.calcularInteres(8, true, false);
	}
	@Test
	void c4() {
		es.calcularInteres(7, false, true);
	}
	@Test
	void c5() {
		es.calcularInteres(5, true, true);
		
	}
}
