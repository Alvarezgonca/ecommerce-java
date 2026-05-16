package ecommerce.dominio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Carrinho {
  private final List<ItemCarrinho> itens = new ArrayList<>();

  public void adicionarItem(Produto produto, int quantidade) {
    itens.add(new ItemCarrinho(produto, quantidade));
  }

  public List<ItemCarrinho> getItens() {
    return Collections.unmodifiableList(itens);
  }

  public boolean estaVazio() {
    return itens.isEmpty();
  }

  public BigDecimal getSubtotal() {
    BigDecimal total = BigDecimal.ZERO;
    for (ItemCarrinho item : itens) {
      total = total.add(item.getPrecoTotal());
    }
    return total;
  }

  public BigDecimal getPesoTotalKg() {
    BigDecimal total = BigDecimal.ZERO;
    for (ItemCarrinho item : itens) {
      total = total.add(item.getPesoTotalKg());
    }
    return total;
  }
}
