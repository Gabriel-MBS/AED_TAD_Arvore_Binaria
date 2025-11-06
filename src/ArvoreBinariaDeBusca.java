public class ArvoreBinariaDeBusca {
    private No raiz;

    public void inserir(int valor) {
        raiz = inserirRec(raiz, valor);
    }

    private No inserirRec(No atual, int valor) {
        if (atual == null)
            return new No(valor);

        if (valor < atual.valor)
            atual.esquerda = inserirRec(atual.esquerda, valor);
        else
            atual.direita = inserirRec(atual.direita, valor);

        return atual;
    }

    public void emOrdem() {
        System.out.print("Percurso em ordem: ");
        emOrdemRec(raiz);
        System.out.println();
    }

    private void emOrdemRec(No atual) {
        if (atual != null) {
            emOrdemRec(atual.esquerda);
            System.out.print(atual.valor + " ");
            emOrdemRec(atual.direita);
        }
    }

    public void mostrarFolhas() {
        System.out.print("Folhas: ");
        mostrarFolhasRec(raiz);
        System.out.println();
    }

    private void mostrarFolhasRec(No atual) {
        if (atual != null) {
            if (atual.esquerda == null && atual.direita == null)
                System.out.print(atual.valor + " ");
            mostrarFolhasRec(atual.esquerda);
            mostrarFolhasRec(atual.direita);
        }
    }

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(No atual) {
        if (atual == null)
            return 0;
        int esquerda = alturaRec(atual.esquerda);
        int direita = alturaRec(atual.direita);
        return Math.max(esquerda, direita) + 1;
    }

    public int getRaizValor() {
        return raiz != null ? raiz.valor : -1;
    }
}
