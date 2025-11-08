package tech.agda.pessoas.Pessoas;

import tech.agda.pessoas.Pessoa;
import tech.agda.pessoas.auxs.Cargo;

import java.time.LocalDate;

public class Funcionario extends Pessoa {
    private int matricula;
    private Cargo cargo;
    private double salario;
    private LocalDate dataAdmissao;

    public void reajustarSalario(double percentual) {
        if (percentual) > 0 {
            this.salario += this.salario * (percentual / 100);
        }
    }
    public Cargo promver(Cargo novoACargo){
        cargo.setCargoNome(novoACargo.getCargoNome());
        return null;
    }
}
