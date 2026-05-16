package ecommerce.factory;

import ecommerce.dominio.Carrinho;
import ecommerce.dominio.Endereco;
import java.math.BigDecimal;

public interface CalculadoraDeFrete {
  BigDecimal calcular(Endereco endereco, Carrinho carrinho);
}
