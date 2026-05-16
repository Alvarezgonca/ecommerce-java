package ecommerce.dominio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Pedido {
  private final String id;
  private final Cliente cliente;
  private final Endereco enderecoEntrega;
  private final List<ItemCarrinho> itens;
  private final BigDecimal subtotal;
  private final BigDecimal custoFrete;
  private final BigDecimal total;
  private final String provedorPagamento;
  private StatusPedido status;
  private ReciboPagamento reciboPagamento;

  public Pedido(String id,
                Cliente cliente,
                Endereco enderecoEntrega,
                List<ItemCarrinho> itens,
                BigDecimal subtotal,
                BigDecimal custoFrete,
                BigDecimal total,
                String provedorPagamento,
                StatusPedido status) {
    this.id = Objects.requireNonNull(id, "id e obrigatorio");
    this.cliente = Objects.requireNonNull(cliente, "cliente e obrigatorio");
    this.enderecoEntrega = Objects.requireNonNull(enderecoEntrega, "enderecoEntrega e obrigatorio");
    Objects.requireNonNull(itens, "itens e obrigatorio");
    this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
    this.subtotal = Objects.requireNonNull(subtotal, "subtotal e obrigatorio");
    this.custoFrete = Objects.requireNonNull(custoFrete, "custoFrete e obrigatorio");
    this.total = Objects.requireNonNull(total, "total e obrigatorio");
    this.provedorPagamento = Objects.requireNonNull(provedorPagamento, "provedorPagamento e obrigatorio");
    this.status = Objects.requireNonNull(status, "status e obrigatorio");
  }

  public String getId() { return id; }
  public Cliente getCliente() { return cliente; }
  public Endereco getEnderecoEntrega() { return enderecoEntrega; }
  public List<ItemCarrinho> getItens() { return itens; }
  public BigDecimal getSubtotal() { return subtotal; }
  public BigDecimal getCustoFrete() { return custoFrete; }
  public BigDecimal getTotal() { return total; }
  public String getProvedorPagamento() { return provedorPagamento; }
  public StatusPedido getStatus() { return status; }
  public ReciboPagamento getReciboPagamento() { return reciboPagamento; }

  public void setStatus(StatusPedido status) {
    this.status = Objects.requireNonNull(status, "status e obrigatorio");
  }

  public void setReciboPagamento(ReciboPagamento reciboPagamento) {
    this.reciboPagamento = reciboPagamento;
  }
}
