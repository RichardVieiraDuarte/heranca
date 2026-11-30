import main.model.personagem.Personagem;
import main.model.personagem.concreto.Arqueiro;
import main.model.personagem.concreto.Guerreira;
import main.model.personagem.concreto.Mago;
import main.model.personagem.concreto.Curandeira;
import java.util.Scanner;
import java.util.ArrayList;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nome = "Leona";

        Guerreira guerreira = new Guerreira(nome);
        Mago mago = new Mago(nome);
        mago.setNome("Varinhas");
        Arqueiro arqueiro = new Arqueiro(nome);
        arqueiro.setNome("Arcos");
        Curandeira curandeira = new Curandeira(nome);
        curandeira.setNome("Curas");
/*

        guerreira.receberDano(20);
        if (guerreira.defender()){
            System.out.println("Defendido!");
        }
        else {
            System.out.println("Nao defendido!");
        }

        System.out.println(guerreira.getNome() + " tem "+ guerreira.getVida() + " pontos de vida.");

        System.out.println("Guerreira é um Personagem");
        System.out.println("Guerreira tem um escudo");
*/
        ArrayList<Personagem> lista = new ArrayList<>();
        lista.add(curandeira);
        lista.add(arqueiro);
        lista.add(mago);
        for (Personagem p : lista){
            p.atacar();
            /*
            Aparece:

            Curas ataca e cura!
            Arcos dispara!
            Varinhas lança fogo!
             */
        }
        //Não da erro
        //Personagem p = new Curandeira("Ana");

        //Da erro
        //Curandeira c = new Personagem("Ana");
    }
