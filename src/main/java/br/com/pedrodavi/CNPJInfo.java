package br.com.pedrodavi;

public class CNPJInfo {
    public String cnpjOriginal;
    public String cnpjSemMascara;
    public String raiz;
    public String ordem;
    public String dv;
    public String dvCalculado;
    public String tipo;
    public boolean valido;
    public boolean contemLetrasProibidas;
    public String mensagemErro;

    public CNPJInfo() {
        this.valido = false;
        this.contemLetrasProibidas = false;
    }

    @Override
    public String toString() {
        return String.format(
                "CNPJ: %s\n" +
                        "Sem máscara: %s\n" +
                        "Tipo: %s\n" +
                        "Raiz: %s\n" +
                        "Ordem: %s\n" +
                        "DV Informado: %s\n" +
                        "DV Calculado: %s\n" +
                        "Válido: %s\n" +
                        "Contém letras proibidas: %s\n" +
                        "Mensagem: %s",
                cnpjOriginal, cnpjSemMascara, tipo, raiz, ordem,
                dv, dvCalculado, valido, contemLetrasProibidas,
                mensagemErro != null ? mensagemErro : "N/A");
    }
}
