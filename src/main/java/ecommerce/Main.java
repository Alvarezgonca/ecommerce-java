package ecommerce;

import ecommerce.dominio.Carrinho;
import ecommerce.dominio.Cliente;
import ecommerce.dominio.Endereco;
import ecommerce.dominio.Pedido;
import ecommerce.dominio.Produto;
import ecommerce.facade.FachadaCheckout;
import ecommerce.factory.FabricaDeProvedor;
import ecommerce.factory.FabricaInternacional;
import ecommerce.factory.FabricaNacional;
import java.math.BigDecimal;

public class Main {
  public static void main(String[] args) {
    Produto notebook = new Produto("P100", "Notebook 14 polegadas", new BigDecimal("3500.00"), new BigDecimal("2.10"));
    Produto mouse = new Produto("P200", "Mouse sem fio", new BigDecimal("120.00"), new BigDecimal("0.20"));

    Carrinho carrinho = new Carrinho();
    carrinho.adicionarItem(notebook, 1);
    carrinho.adicionarItem(mouse, 2);

    Cliente cliente = new Cliente("Maria Silva", "maria@exemplo.com");
    Endereco endereco = new Endereco("Rua Central 123", "Vassouras", "RJ", "27700-000", "BR");

    FabricaDeProvedor fabrica = "BR".equalsIgnoreCase(endereco.getPais())
        ? new FabricaNacional()
        : new FabricaInternacional();

    FachadaCheckout checkout = new FachadaCheckout(fabrica);
    Pedido pedido = checkout.finalizarCompra(carrinho, cliente, endereco);

    System.out.println("=== Resultado do Checkout ===");
    System.out.println("ID do pedido: " + pedido.getId());
    System.out.println("Cliente: " + pedido.getCliente().getNome());
    System.out.println("Status: " + pedido.getStatus());
    System.out.println("Provedor de pagamento: " + pedido.getProvedorPagamento());
    System.out.println("Subtotal: " + pedido.getSubtotal());
    System.out.println("Frete: " + pedido.getCustoFrete());
    System.out.println("Total: " + pedido.getTotal());
    if (pedido.getReciboPagamento() != null) {
      System.out.println("Transacao: " + pedido.getReciboPagamento().getIdTransacao());
      System.out.println("Mensagem: " + pedido.getReciboPagamento().getMensagem());
    }
  }
}
