package calculadora;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Classe para teste da calculadora")
public class CalculadoraTest {

	private Calculadora calc;

	@BeforeEach
	public void inicializa() {
		calc = new Calculadora();
	}

	@DisplayName("Testa a soma de dois números")
	@Test
	public void testSomaDoisNumeros() {
		int soma = calc.soma(4, 5);
		Assertions.assertEquals(9, soma);
	}

	@Test
	public void testDivisaoDoisNumeros() {
		int divisao = calc.divisao(8, 4);
		assertTrue(divisao == 2);
	}

	@Test
	public void testDivisaoPorZero() {
		try {
			int divisao = calc.divisao(8, 0);
			fail("Exceção não lançada");
		}catch (ArithmeticException e) {
			assertEquals("/ by zero", e.getMessage());
		}
	}

	@Test
	public void testDivisaoPorZeroComAssertThrows() {
		assertThrows(ArithmeticException.class,
				() -> calc.divisao(8, 0));
	}

	// Meus testes

	// Teste para a função de multiplicação
	@Test
	public void testMultiplicacaoDoisNumeros() {
		int multiplicacao = calc.multiplicacao(2, 3);
		assertTrue(multiplicacao == 6);
	}

	// Teste da função de somatorio
	@Test
	public void testSomatorio() {
		int somatorio = calc.somatoria(10);
		assertTrue(somatorio == 55);
	}

	// Testes da função compara (maior, menor e igual)
	@Test
	public void testComparaNumeroMaior() {
		int compara = calc.compara(5, 2);
		Assertions.assertEquals(1, compara);
	}
	@Test
	public void testComparaNumeroMenor() {
		int compara = calc.compara(2, 5);
		Assertions.assertEquals(-1, compara);
	}
	@Test
	public void testComparaNumeroIgual() {
		int compara = calc.compara(5, 5);
		Assertions.assertEquals(0, compara);
	}

	// Testes gerados com o claude/IA

	@Test
	@DisplayName("Testa a soma com números negativos")
	public void testSomaComNumerosNegativos() {
		int soma = calc.soma(-4, -5);
		Assertions.assertEquals(-9, soma);
	}

	@Test
	@DisplayName("Testa a subtração de dois números")
	public void testSubtracaoDoisNumeros() {
		int subtracao = calc.subtracao(10, 4);
		Assertions.assertEquals(6, subtracao);
	}

	@Test
	@DisplayName("Testa a subtração resultando em número negativo")
	public void testSubtracaoResultadoNegativo() {
		int subtracao = calc.subtracao(4, 10);
		Assertions.assertEquals(-6, subtracao);
	}

	@Test
	@DisplayName("Testa a multiplicação por zero")
	public void testMultiplicacaoPorZero() {
		int multiplicacao = calc.multiplicacao(7, 0);
		Assertions.assertEquals(0, multiplicacao);
	}

	@Test
	@DisplayName("Testa a multiplicação com números negativos")
	public void testMultiplicacaoComNumerosNegativos() {
		int multiplicacao = calc.multiplicacao(-2, 3);
		Assertions.assertEquals(-6, multiplicacao);
	}

	@Test
	@DisplayName("Testa a divisão com resultado negativo")
	public void testDivisaoComResultadoNegativo() {
		int divisao = calc.divisao(-8, 4);
		Assertions.assertEquals(-2, divisao);
	}

	@Test
	@DisplayName("Testa o somatório de zero")
	public void testSomatorioDeZero() {
		int somatorio = calc.somatoria(0);
		Assertions.assertEquals(0, somatorio);
	}

	@Test
	@DisplayName("Testa se número negativo é considerado positivo")
	public void testEhPositivoComNumeroNegativo() {
		Assertions.assertFalse(calc.ehPositivo(-1));
	}

	@Test
	@DisplayName("Testa se zero é considerado positivo")
	public void testEhPositivoComZero() {
		Assertions.assertTrue(calc.ehPositivo(0));
	}

	@Test
	@DisplayName("Testa se número positivo é considerado positivo")
	public void testEhPositivoComNumeroPositivo() {
		Assertions.assertTrue(calc.ehPositivo(10));
	}
}
