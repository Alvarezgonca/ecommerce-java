package ecommerce.factory;

import ecommerce.dominio.Pedido;
import ecommerce.dominio.ReciboPagamento;
import java.math.BigDecimal;

public interface GatewayPagamento {
  ReciboPagamento processarPagamento(Pedido pedido, BigDecimal valor);
}
