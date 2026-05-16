package ecommerce.adapter;

import ecommerce.dominio.Carrinho;
import ecommerce.dominio.Endereco;
import ecommerce.factory.CalculadoraDeFrete;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class AdaptadorDeFrete implements CalculadoraDeFrete {
  private final ApiFreteLegada apiLegada;

  public AdaptadorDeFrete(ApiFreteLegada apiLegada) {
    this.apiLegada = Objects.requireNonNull(apiLegada, "apiLegada e obrigatoria");
  }

  @Override
  public BigDecimal calcular(Endereco endereco, Carrinho carrinho) {
    double peso = carrinho.getPesoTotalKg().doubleValue();
    int centavos = apiLegada.obterTarifaEmCentavos(endereco.getCep(), peso);
    return BigDecimal.valueOf(centavos)
        .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
  }
}
