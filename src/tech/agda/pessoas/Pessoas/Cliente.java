package tech.agda.pessoas.Pessoas;

import tech.agda.pessoas.Pessoa;
import tech.agda.pessoas.auxs.Profissao;

public class Cliente extends Pessoa {
    private String codigo;
    private Profissao profissao;

    public Cliente(Profissao profissao, String codigo) {
        this.profissao = profissao;
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Profissao getProfissao() {
        return profissao;
    }

    public void setProfissao(Profissao profissao) {
        this.profissao = profissao;
    }
}
