//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ListaDuplamenteLigada<Integer> numeros = new ListaDuplamenteLigada<>();

        numeros.adicionarNoFim(10);
        numeros.adicionarNoFim(20);
        numeros.adicionarNoFim(30);
        numeros.adicionarNoFim(40);

        numeros.removerNaPosicao(2);
        numeros.imprimirLista();
    }
}