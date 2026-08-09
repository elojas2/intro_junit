package carrinho;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
	

	// Testes
	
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
}