package ecommerce.dominio;

import java.math.BigDecimal;
import java.util.Objects;

public class ItemCarrinho {
  private final Produto produto;
  private final int quantidade;

  public ItemCarrinho(Produto produto, int quantidade) {
    this.produto = Objects.requireNonNull(produto, "produto e obrigatorio");
    if (quantidade <= 0) {
      throw new IllegalArgumentException("quantidade deve ser positiva");
    }
    this.quantidade = quantidade;
  }

  public Produto getProduto() { return produto; }
  public int getQuantidade() { return quantidade; }

  public BigDecimal getPrecoTotal() {
    return produto.getPrecoUnitario().multiply(new BigDecimal(quantidade));
  }

  public BigDecimal getPesoTotalKg() {
    return produto.getPesoKg().multiply(new BigDecimal(quantidade));
  }
}
