package teste;

import com.enzo.estruturadados.lista.Arvore;
import com.enzo.estruturadados.lista.NoBinario;

public class ArvoreApp {
    public static void main(String[] args) {
        Arvore<Integer> arvore = new Arvore<>();


        arvore.insert(3);
        arvore.insert(4);
        arvore.insert(5);
        arvore.insert(1);
        arvore.insert(2);
        arvore.insert(0);
        arvore.printInOrdem();
        arvore.printPreOrdem();
        arvore.printPosOrdem();
        arvore.find(1);
        arvore.find(0);
        arvore.find(4);
        System.out.println("O valor mínimo nessa árvore é: "+arvore.findMin());
        System.out.println("O valor máximo nessa árvore é: "+arvore.findMax());
        arvore.remove(3);

        arvore.printInOrdem();



    }

}
