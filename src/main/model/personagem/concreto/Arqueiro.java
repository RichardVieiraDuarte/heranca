package main.model.personagem.concreto;

import main.model.personagem.Personagem;

public class Arqueiro extends Personagem {
    private int flechas = 10;

    public Arqueiro(String nome) {
        super(nome);
    }
    public void atirar() {
        flechas = flechas - 1;
        System.out.println(nome + " atira!");
    }
    @Override
    public void atacar() {
        System.out.println(nome + " dispara!");
    }

}
