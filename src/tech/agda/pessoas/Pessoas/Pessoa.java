package tech.agda.pessoas;

import tech.agda.pessoas.auxs.Endereco;
import tech.agda.pessoas.auxs.Telefone;

import java.time.LocalDate;
import java.time.Period;

public class Pessoa {
    protected String nome;
    protected LocalDate dataNascimento;
    protected Telefone telsContato;
    protected Endereco endereco;

    public int obterIdade(){
        // diferença entre o ano atual e o ano de nascimento
       if (dataNascimento == null) {
           return 0;
       }
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Telefone getTelsContato() {
        return telsContato;
    }

    public void setTelsContato(Telefone telsContato) {
        this.telsContato = telsContato;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}