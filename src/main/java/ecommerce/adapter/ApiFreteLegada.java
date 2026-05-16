package ecommerce.adapter;

public class ApiFreteLegada {
  public int obterTarifaEmCentavos(String cep, double pesoKg) {
    int base = 1500;
    int porKg = 400;
    int unidades = (int) Math.ceil(Math.max(1.0, pesoKg));
    int total = base + (porKg * unidades);
    if (cep != null && cep.startsWith("1")) {
      total += 200;
    }
    return total;
  }
}
