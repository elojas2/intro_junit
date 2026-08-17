package jokenpo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Classe para teste do jokenpo")
public class JokenpoTest {

	private Jokenpo jokenpo;

	@BeforeEach
	public void inicializa() {
		jokenpo = new Jokenpo();
	}

	// Meus Testes
	// Análise: insuficiente. Cobre só um caso de vitória e o empate, faltando os demais
	// pares de vitória/derrota (papel x pedra, pedra x tesoura, tesoura x papel e seus
	// inversos) e as entradas inválidas — esses casos só foram cobertos depois, na seção
	// de testes gerados com IA abaixo.

	// Teste para vitória de jogador 1 (tesoura vence papel)
	@Test
	public void testJogador1Vence() {
		assertEquals(1, jokenpo.jogar(3, 1));
	}

	// Teste para empate
	@Test
	public void testEmpate() {
		assertEquals(0, jokenpo.jogar(2, 2));
	}

	// Testes gerados com o claude/IA

	@Test
	@DisplayName("Papel vence pedra")
	public void testPapelVencePedra() {
		assertEquals(1, jokenpo.jogar(1, 2));
	}

	@Test
	@DisplayName("Pedra vence tesoura")
	public void testPedraVenceTesoura() {
		assertEquals(1, jokenpo.jogar(2, 3));
	}

	@Test
	@DisplayName("Jogador 2 vence quando jogador 1 perde de papel")
	public void testJogador2VencePapel() {
		assertEquals(2, jokenpo.jogar(2, 1));
	}

	@Test
	@DisplayName("Jogador 2 vence quando jogador 1 perde de pedra")
	public void testJogador2VencePedra() {
		assertEquals(2, jokenpo.jogar(3, 2));
	}

	@Test
	@DisplayName("Jogador 2 vence quando jogador 1 perde de tesoura")
	public void testJogador2VenceTesoura() {
		assertEquals(2, jokenpo.jogar(1, 3));
	}

	@Test
	@DisplayName("Escolha inválida do jogador 1 retorna -1")
	public void testEscolhaInvalidaJogador1() {
		assertEquals(-1, jokenpo.jogar(0, 1));
	}

	@Test
	@DisplayName("Escolha inválida do jogador 2 retorna -1")
	public void testEscolhaInvalidaJogador2() {
		assertEquals(-1, jokenpo.jogar(1, 4));
	}
}
