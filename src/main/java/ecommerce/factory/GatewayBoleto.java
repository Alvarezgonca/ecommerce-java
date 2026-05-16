package ecommerce.factory;

import ecommerce.dominio.Pedido;
import ecommerce.dominio.ReciboPagamento;
import java.math.BigDecimal;

public class GatewayBoleto implements GatewayPagamento {
  @Override
  public ReciboPagamento processarPagamento(Pedido pedido, BigDecimal valor) {
    return new ReciboPagamento(
        "PagamentoBoleto",
        "BLT-" + System.currentTimeMillis(),
        true,
        "Boleto gerado com sucesso"
    );
  }
}
