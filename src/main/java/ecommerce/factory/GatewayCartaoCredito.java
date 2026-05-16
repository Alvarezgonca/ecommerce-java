package ecommerce.factory;

import ecommerce.dominio.Pedido;
import ecommerce.dominio.ReciboPagamento;
import java.math.BigDecimal;

public class GatewayCartaoCredito implements GatewayPagamento {
  @Override
  public ReciboPagamento processarPagamento(Pedido pedido, BigDecimal valor) {
    boolean aprovado = valor.compareTo(new BigDecimal("5000.00")) <= 0;
    String mensagem = aprovado ? "Cartao aprovado" : "Cartao recusado";
    return new ReciboPagamento(
        "PagamentoCartao",
        "CRD-" + System.currentTimeMillis(),
        aprovado,
        mensagem
    );
  }
}
