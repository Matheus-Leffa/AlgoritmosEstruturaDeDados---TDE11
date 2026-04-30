public class ListaDuplamenteLigada<T> {
    private No<T> inicio;
    private No<T> fim;
    private int tamanho;

    public ListaDuplamenteLigada() {
        this.inicio = null;
        this.fim = null;
    }

    //MÉTODOS DE INSERÇÃO
    public void adicionarNoInicio(T elemento){
        No<T> novoNo = new No<>(elemento);
        if(inicio == null) {
            inicio = novoNo;
            fim = novoNo;
        }else{
            novoNo.proximo = inicio;
            inicio.anterior = novoNo;
            inicio = novoNo;
        }

        tamanho++;
    }

    public void adicionarNoFim(T elemento){
        No<T> novoNo = new No<>(elemento);
        if(inicio == null){
            inicio = novoNo;
            fim = novoNo;
        }else{
            fim.proximo = novoNo;
            novoNo.anterior = fim;
            fim = novoNo;
        }

        tamanho++;
    }

    public void adicionarNaPosicao(int posicao, T elemento){

        if(posicao < 0 || posicao > this.tamanho){
            throw new IllegalArgumentException("Posição inválida");
        }

        if(posicao == 0){
            adicionarNoInicio(elemento);
        }else if(posicao == tamanho){
            adicionarNoFim(elemento);
        } else {
            No<T> novo = new No<>(elemento);

            No<T> atual = buscarNo(posicao); // nó que atualmente está na posição

            novo.setProximo(atual);
            novo.setAnterior(atual.getAnterior());

            atual.getAnterior().setProximo(novo);
            atual.setAnterior(novo);
            tamanho++;
        }


    }

    //MÉTODOS DE REMOÇÃO
    public void removerDoInicio(){
        if (estaVazia()){
            System.out.println("Lista vazia");
            return;
        }else{
            No<T> atual = inicio;
            inicio = atual.proximo;
            if (inicio != null) {
                inicio.anterior = null;
            } else {
                fim = null;
            }
        }
        tamanho--;
    }

    public void removerDoFim(){
        if(estaVazia()) {
            System.out.println("Lista vazia");
            return;
        }

        // Caso: apenas 1 elemento
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }

        tamanho--;
    }

    public void removerNaPosicao(int posicao) {

        if (posicao < 0 || posicao >= this.tamanho) {
            throw new IllegalArgumentException("Posição inválida");
        }

        // Caso 1: remover do início
        if (posicao == 0) {
            removerDoInicio();

            // Caso 2: remover do fim
        } else if (posicao == tamanho - 1) {
            removerDoFim();

            // Caso 3: remover do meio
        } else {
            No<T> atual = buscarNo(posicao);

            atual.getAnterior().setProximo(atual.getProximo());
            atual.getProximo().setAnterior(atual.getAnterior());
        }

        tamanho--;
    }

    public void removerPorValor(T elemento) {
        if (inicio == null) return;

        No<T> atual = inicio;

        while (atual != null) {

            if (atual.elemento.equals(elemento)) {

                //Cenário 1: Remover do início
                if (atual == inicio) {
                    removerDoInicio();

                    //Cenário 2: Remove o último
                } else if (atual == fim) {
                    removerDoFim();

                    //Cenário 3: Remove no meio
                } else {
                    atual.anterior.proximo = atual.proximo;
                    atual.proximo.anterior = atual.anterior;
                }

                tamanho--;
                return;
            }
            atual = atual.proximo;
        }
    }

    //MÉTODOS DE BUSCA
    public boolean buscaPorValor(T elemento){
        No<T> atual = inicio;
        while(atual != null){
            if(atual.elemento.equals(elemento)){
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    public No<T> buscarNo(int posicao) {

        if (posicao < 0 || posicao >= this.tamanho) {
            throw new IllegalArgumentException("Posição não existe");
        }

        No<T> atual;

        // Decide de onde começar
        if (posicao < tamanho / 2) {
            atual = inicio;
            for (int i = 0; i < posicao; i++) {
                atual = atual.getProximo();
            }
        } else {
            atual = fim;
            for (int i = tamanho - 1; i > posicao; i--) {
                atual = atual.getAnterior();
            }
        }

        return atual;
    }

    public T buscaPorPosicao(int posicao){
        return this.buscarNo(posicao).getElemento();
    }

    //MÉTODOS DE ATUALIZAÇÃO
    public void atualizar(int posicao, T novoValor) {
        if (posicao < 0 || posicao >= this.tamanho) {
            throw new IllegalArgumentException("Posição inválida");
        }

        No<T> noAtual = this.buscarNo(posicao);
        noAtual.setElemento(novoValor);
    }

    //MÉTODOS AUXILIARES
    public int getTamanho() {
        return tamanho;
    }

    public boolean estaVazia(){
        return tamanho == 0;
    }

    public void imprimirLista(){
        No<T> atual = inicio;

        if(inicio == null){
            System.out.println("Lista vazia");
            return;
        }
        while(atual != null){
            System.out.print(" <- "+ atual.elemento + " -> ");
            atual = atual.proximo;
        }
        System.out.println();
    }

    public void limparLista(){
        for(No<T> atual = this.inicio; atual != null;){
            No<T> proximo = atual.getProximo();
            atual.setElemento(null);
            atual.setProximo(null);
            atual = proximo;
        }

        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }
}
