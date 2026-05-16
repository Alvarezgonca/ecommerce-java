package ecommerce.dominio;

import java.math.BigDecimal;
import java.util.Objects;

public class Produto {
  private final String id;
  private final String nome;
  private final BigDecimal precoUnitario;
  private final BigDecimal pesoKg;

  public Produto(String id, String nome, BigDecimal precoUnitario, BigDecimal pesoKg) {
    this.id = exigirNaoVazio(id, "id");
    this.nome = exigirNaoVazio(nome, "nome");
    this.precoUnitario = exigirPositivo(precoUnitario, "precoUnitario");
    this.pesoKg = exigirPositivo(pesoKg, "pesoKg");
  }

  public String getId() { return id; }
  public String getNome() { return nome; }
  public BigDecimal getPrecoUnitario() { return precoUnitario; }
  public BigDecimal getPesoKg() { return pesoKg; }

  private static String exigirNaoVazio(String valor, String campo) {
    Objects.requireNonNull(valor, campo + " e obrigatorio");
    if (valor.trim().isEmpty()) {
      throw new IllegalArgumentException(campo + " e obrigatorio");
    }
    return valor;
  }

  private static BigDecimal exigirPositivo(BigDecimal valor, String campo) {
    Objects.requireNonNull(valor, campo + " e obrigatorio");
    if (valor.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException(campo + " deve ser positivo");
    }
    return valor;
  }
}
