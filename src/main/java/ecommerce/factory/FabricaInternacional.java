package ecommerce.factory;

public class FabricaInternacional implements FabricaDeProvedor {
  @Override
  public GatewayPagamento criarGatewayPagamento() {
    return new GatewayCartaoCredito();
  }

  @Override
  public CalculadoraDeFrete criarCalculadoraDeFrete() {
    return new CalculadoraFreteSimples();
  }

  @Override
  public String nomeProvedor() {
    return "ProvedorInternacional";
  }
}
