package ecommerce.builder;

import ecommerce.dominio.Carrinho;
import ecommerce.dominio.Cliente;
import ecommerce.dominio.Endereco;
import ecommerce.dominio.ItemCarrinho;
import ecommerce.dominio.Pedido;
import ecommerce.dominio.StatusPedido;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class ConstrutorDePedido {
  private Carrinho carrinho;
  private Cliente cliente;
  private Endereco enderecoEntrega;
  private BigDecimal custoFrete;
  private String provedorPagamento;

  public ConstrutorDePedido comCarrinho(Carrinho carrinho) {
    this.carrinho = carrinho;
    return this;
  }

  public ConstrutorDePedido comCliente(Cliente cliente) {
    this.cliente = cliente;
    return this;
  }

  public ConstrutorDePedido comEnderecoEntrega(Endereco enderecoEntrega) {
    this.enderecoEntrega = enderecoEntrega;
    return this;
  }

  public ConstrutorDePedido comCustoFrete(BigDecimal custoFrete) {
    this.custoFrete = custoFrete;
    return this;
  }

  public ConstrutorDePedido comProvedorPagamento(String provedorPagamento) {
    this.provedorPagamento = provedorPagamento;
    return this;
  }

  public Pedido construir() {
    Objects.requireNonNull(carrinho, "carrinho e obrigatorio");
    Objects.requireNonNull(cliente, "cliente e obrigatorio");
    Objects.requireNonNull(enderecoEntrega, "enderecoEntrega e obrigatorio");
    Objects.requireNonNull(custoFrete, "custoFrete e obrigatorio");
    Objects.requireNonNull(provedorPagamento, "provedorPagamento e obrigatorio");
    if (custoFrete.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("custoFrete deve ser zero ou positivo");
    }

    BigDecimal subtotal = arredondar(carrinho.getSubtotal());
    BigDecimal frete = arredondar(custoFrete);
    BigDecimal total = arredondar(subtotal.add(frete));

    List<ItemCarrinho> itens = new ArrayList<>(carrinho.getItens());

    return new Pedido(
        UUID.randomUUID().toString(),
        cliente,
        enderecoEntrega,
        itens,
        subtotal,
        frete,
        total,
        provedorPagamento,
        StatusPedido.CRIADO
    );
  }

  private static BigDecimal arredondar(BigDecimal valor) {
    return valor.setScale(2, RoundingMode.HALF_UP);
  }
}
