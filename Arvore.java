package com.enzo.estruturadados.lista;

public class Arvore <T> {
    private NoBinario<T> raiz;

    public Arvore() {
        this.raiz = null;
    }

    public void insert(int valor) {
        raiz = insert(valor, raiz);
    }

   private NoBinario insert(int valor, NoBinario t){
        if(t == null){
            t = new NoBinario<>(valor, null, null);
        } else if(valor < t.getValor()){
            t.setEsquerdo(insert(valor, t.getEsquerdo()));
        } else if(valor > t.getValor()){
            t.setDireito(insert(valor, t.getDireito()));
        }
        return t;
   }

    public boolean isEmpty(){
        return this.raiz == null;
    }

    public void printInOrdem(){
        if(isEmpty()){
            System.out.println("Árvore vazia!");
        }else{
            System.out.println("Percurso em ordem");
            printInOrdem(raiz);
        }
    }

    private void printInOrdem(NoBinario t){
        //percorre a árvore em ordem
        if(t!=null){
            printInOrdem(t.getEsquerdo());
            System.out.println(t.getValor());
            printInOrdem(t.getDireito());
        }
    }

    public void printPreOrdem(){
        if(isEmpty()){
            System.out.println("Árvore vazia!");
        } else{
            System.out.println("Percurso pré-ordem:");
            printPreOrdem(raiz);
        }
    }

    private void printPreOrdem(NoBinario t){
        if(t!=null){
            System.out.println(t.getValor());
            printPreOrdem(t.getEsquerdo());
            printPreOrdem(t.getDireito());
        }
    }

    public void printPosOrdem(){
        if(isEmpty()){
            System.out.println("Árvore vazia");
        } else{
            System.out.println("Percusso pós-ordem:");
            printPosOrdem(raiz);
        }
    }

    private void printPosOrdem(NoBinario t){
        if(t != null){
            printPosOrdem(t.getEsquerdo());
            printPosOrdem(t.getDireito());
            System.out.println(t.getValor());
        }
    }
    public boolean find(int valor){
        return find(valor, raiz)!=null ? true: false;
    }

    private NoBinario find(int valor, NoBinario t){
        if(t == null){
            System.out.println("Valor não encontrado.");
            return null;
        }
        else if(valor < t.getValor()){
            return find(valor, t.getEsquerdo());
        }
        else if (valor > t.getValor()){
            return find(valor, t.getDireito());
        } else{
            System.out.println("Valor "+t.getValor()+" encontrado!");
            return t;
        }
    }

    public int findMin(){
        if(isEmpty()){
            System.out.println("Árvore vazia!");
        }
        return findMin(raiz).getValor();
    }

    private NoBinario findMin(NoBinario t){
        if(t == null){
            return null;
        } else if(t.getEsquerdo() == null){
            return t;
        }
        return findMin(t.getEsquerdo());
    }


    public int findMax(){
        if(isEmpty()){
            System.out.println("Árvore vazia!");
        }
        return findMax(raiz).getValor();
    }

    private NoBinario findMax(NoBinario t){
        if(t == null){
            return null;
        }
        else if(t.getDireito() == null){
            return t;
        }
        return findMax(t.getDireito());
    }

    public void remove(int valor) {
        raiz = remove(valor, raiz);
    }

    private NoBinario remove(int valor, NoBinario t) {
        if (t == null) {
            System.out.println("Valor " + valor + " não encontrado na árvore.");
            return null;
        }

        if (valor < t.getValor()) {
            t.setEsquerdo(remove(valor, t.getEsquerdo()));
        }
        else if (valor > t.getValor()) {
            t.setDireito(remove(valor, t.getDireito()));
        }
        else {



            if (t.getEsquerdo() != null && t.getDireito() != null) {
                NoBinario min = findMin(t.getDireito());
                t.setValor(min.getValor());
                t.setDireito(remove(min.getValor(), t.getDireito()));
            }

            else {
                if (t.getEsquerdo() != null) {
                   
                    t = t.getEsquerdo();
                }
                else if (t.getDireito() != null) {

                    t = t.getDireito();
                }
                else {

                    t = null;
                }
            }
        }

        return t;
    }




    @Override
    public String toString() {
        return "Arvore{" +
                "raiz=" + raiz +
                '}';
    }
}
