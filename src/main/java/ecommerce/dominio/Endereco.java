package ecommerce.dominio;

import java.util.Objects;

public class Endereco {
  private final String rua;
  private final String cidade;
  private final String estado;
  private final String cep;
  private final String pais;

  public Endereco(String rua, String cidade, String estado, String cep, String pais) {
    this.rua = exigirNaoVazio(rua, "rua");
    this.cidade = exigirNaoVazio(cidade, "cidade");
    this.estado = exigirNaoVazio(estado, "estado");
    this.cep = exigirNaoVazio(cep, "cep");
    this.pais = exigirNaoVazio(pais, "pais");
  }

  public String getRua() { return rua; }
  public String getCidade() { return cidade; }
  public String getEstado() { return estado; }
  public String getCep() { return cep; }
  public String getPais() { return pais; }

  private static String exigirNaoVazio(String valor, String campo) {
    Objects.requireNonNull(valor, campo + " e obrigatorio");
    if (valor.trim().isEmpty()) {
      throw new IllegalArgumentException(campo + " e obrigatorio");
    }
    return valor;
  }
}
