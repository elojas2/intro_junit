package carrinho;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

@DisplayName("Classe para teste do carrinho")
public class CarrinhoTest {

	private Carrinho carrinho;
	private Produto  item1;
	private Produto  item2;

	@BeforeEach
	public void inicializa() {
		carrinho = new Carrinho();
		item1 	 = new Produto("item 1", 100.00);
		item2 	 = new Produto("item 2", 20.00);
	}

	// Meus Testes
	// Análise: insuficiente. Cobre apenas o caminho feliz (adicionar, remover e somar valores
	// com carrinho pré-populado). Não há casos de carrinho vazio, remoção de item inexistente
	// (exceção), nem valores/itens duplicados ou nulos — esses casos só foram cobertos depois,
	// na seção de testes gerados com IA abaixo.

	// Teste para adição de itens
	@Test
	public void testAdicionarItem() {
		carrinho.addItem(item1);
		carrinho.addItem(item2);
		assertEquals(2, carrinho.getQtdeItems());
	}

	// Teste para remoção de itens
	@Test
	public void testRemoverItem() throws ProdutoNaoEncontradoException {
		carrinho.addItem(item1);
		carrinho.addItem(item2);
		carrinho.removeItem(item1);
		assertEquals(1, carrinho.getQtdeItems());
	}

	// Teste para calculo total dos itens
	@Test public void testCalculaValorTotal() {
		carrinho.addItem(item1);
		carrinho.addItem(item2);
		assertEquals(120, carrinho.getValorTotal());
	}

	// Testes gerados com o claude/IA

	@Test
	@DisplayName("Testa se carrinho vazio tem zero itens")
	public void testCarrinhoVazioTemZeroItens() {
		assertEquals(0, carrinho.getQtdeItems());
	}

	@Test
	@DisplayName("Testa se carrinho vazio tem valor total zero")
	public void testCarrinhoVazioValorTotalZero() {
		assertEquals(0.0, carrinho.getValorTotal());
	}

	@Test
	@DisplayName("Testa remover item inexistente lança exceção")
	public void testRemoverItemInexistenteLancaExcecao() {
		Assertions.assertThrows(ProdutoNaoEncontradoException.class,
				() -> carrinho.removeItem(item1));
	}

	@Test
	@DisplayName("Testa esvaziar carrinho remove todos os itens")
	public void testEsvaziaCarrinho() {
		carrinho.addItem(item1);
		carrinho.addItem(item2);
		carrinho.esvazia();
		assertEquals(0, carrinho.getQtdeItems());
	}

	@Test
	@DisplayName("Testa esvaziar carrinho zera o valor total")
	public void testEsvaziaCarrinhoZeraValorTotal() {
		carrinho.addItem(item1);
		carrinho.addItem(item2);
		carrinho.esvazia();
		assertEquals(0.0, carrinho.getValorTotal());
	}
}
