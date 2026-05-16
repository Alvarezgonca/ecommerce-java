package ecommerce.factory;

import ecommerce.adapter.AdaptadorDeFrete;
import ecommerce.adapter.ApiFreteLegada;

public class FabricaNacional implements FabricaDeProvedor {
  @Override
  public GatewayPagamento criarGatewayPagamento() {
    return new GatewayBoleto();
  }

  @Override
  public CalculadoraDeFrete criarCalculadoraDeFrete() {
    return new AdaptadorDeFrete(new ApiFreteLegada());
  }

  @Override
  public String nomeProvedor() {
    return "ProvedorNacional";
  }
}
