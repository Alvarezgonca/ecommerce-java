package ecommerce.dominio;

import java.util.Objects;

public class ReciboPagamento {
  private final String nomeProvedor;
  private final String idTransacao;
  private final boolean sucesso;
  private final String mensagem;

  public ReciboPagamento(String nomeProvedor, String idTransacao, boolean sucesso, String mensagem) {
    this.nomeProvedor = Objects.requireNonNull(nomeProvedor, "nomeProvedor e obrigatorio");
    this.idTransacao = Objects.requireNonNull(idTransacao, "idTransacao e obrigatorio");
    this.sucesso = sucesso;
    this.mensagem = Objects.requireNonNull(mensagem, "mensagem e obrigatorio");
  }

  public String getNomeProvedor() { return nomeProvedor; }
  public String getIdTransacao() { return idTransacao; }
  public boolean isSucesso() { return sucesso; }
  public String getMensagem() { return mensagem; }
}
