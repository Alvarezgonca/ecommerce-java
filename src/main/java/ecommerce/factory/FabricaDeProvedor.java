package ecommerce.factory;

public interface FabricaDeProvedor {
  GatewayPagamento criarGatewayPagamento();
  CalculadoraDeFrete criarCalculadoraDeFrete();
  String nomeProvedor();
}
