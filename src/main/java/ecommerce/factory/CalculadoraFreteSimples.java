package ecommerce.factory;

import ecommerce.dominio.Carrinho;
import ecommerce.dominio.Endereco;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculadoraFreteSimples implements CalculadoraDeFrete {
  @Override
  public BigDecimal calcular(Endereco endereco, Carrinho carrinho) {
    BigDecimal base = new BigDecimal("20.00");
    BigDecimal porKg = new BigDecimal("6.00");
    BigDecimal peso = carrinho.getPesoTotalKg();

    BigDecimal custo = base.add(peso.multiply(porKg));
    if (!"BR".equalsIgnoreCase(endereco.getPais())) {
      custo = custo.add(new BigDecimal("15.00"));
    }
    return custo.setScale(2, RoundingMode.HALF_UP);
  }
}
