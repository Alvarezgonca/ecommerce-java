package ecommerce.facade;

import ecommerce.builder.ConstrutorDePedido;
import ecommerce.dominio.Carrinho;
import ecommerce.dominio.Cliente;
import ecommerce.dominio.Endereco;
import ecommerce.dominio.Pedido;
import ecommerce.dominio.ReciboPagamento;
import ecommerce.dominio.StatusPedido;
import ecommerce.factory.CalculadoraDeFrete;
import ecommerce.factory.FabricaDeProvedor;
import ecommerce.factory.GatewayPagamento;
import java.math.BigDecimal;
import java.util.Objects;

public class FachadaCheckout {
  private final FabricaDeProvedor fabrica;

  public FachadaCheckout(FabricaDeProvedor fabrica) {
    this.fabrica = Objects.requireNonNull(fabrica, "fabrica e obrigatoria");
  }

  public Pedido finalizarCompra(Carrinho carrinho, Cliente cliente, Endereco endereco) {
    Objects.requireNonNull(carrinho, "carrinho e obrigatorio");
    Objects.requireNonNull(cliente, "cliente e obrigatorio");
    Objects.requireNonNull(endereco, "endereco e obrigatorio");
    if (carrinho.estaVazio()) {
      throw new IllegalArgumentException("carrinho esta vazio");
    }

    CalculadoraDeFrete calculadora = fabrica.criarCalculadoraDeFrete();
    BigDecimal custoFrete = calculadora.calcular(endereco, carrinho);

    Pedido pedido = new ConstrutorDePedido()
        .comCarrinho(carrinho)
        .comCliente(cliente)
        .comEnderecoEntrega(endereco)
        .comCustoFrete(custoFrete)
        .comProvedorPagamento(fabrica.nomeProvedor())
        .construir();

    GatewayPagamento gateway = fabrica.criarGatewayPagamento();
    ReciboPagamento recibo = gateway.processarPagamento(pedido, pedido.getTotal());

    pedido.setReciboPagamento(recibo);
    pedido.setStatus(recibo.isSucesso() ? StatusPedido.PAGO : StatusPedido.PAGAMENTO_FALHOU);

    return pedido;
  }
}
