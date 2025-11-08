package tech.agda.pessoas.auxs;

public class Telefone {
    private String ddi;
    private String ddd;
    private String numeroTelefone;

    public Telefone(String numeroTelefone, String ddd, String ddi) {
        this.numeroTelefone = numeroTelefone;
        this.ddd = ddd;
        this.ddi = ddi;
    }

    public String getNumeroTelefone() {
        return numeroTelefone;
    }

    public void setNumeroTelefone(String numeroTelefone) {
        this.numeroTelefone = numeroTelefone;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public String getDdi() {
        return ddi;
    }

    public void setDdi(String ddi) {
        this.ddi = ddi;
    }
}
