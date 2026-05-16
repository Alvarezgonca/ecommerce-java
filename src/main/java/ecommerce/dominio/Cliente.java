package ecommerce.dominio;

import java.util.Objects;

public class Cliente {
  private final String nome;
  private final String email;

  public Cliente(String nome, String email) {
    this.nome = exigirNaoVazio(nome, "nome");
    this.email = exigirNaoVazio(email, "email");
  }

  public String getNome() { return nome; }
  public String getEmail() { return email; }

  private static String exigirNaoVazio(String valor, String campo) {
    Objects.requireNonNull(valor, campo + " e obrigatorio");
    if (valor.trim().isEmpty()) {
      throw new IllegalArgumentException(campo + " e obrigatorio");
    }
    return valor;
  }
}
