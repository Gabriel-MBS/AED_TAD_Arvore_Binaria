public class Main {
    public static void main(String[] args) {
        ArvoreBinariaDeBusca arvore = new ArvoreBinariaDeBusca();

        // RA: 2403041
        int[] ra = {2, 4, 0, 3, 0, 4, 1};

        System.out.println("Construindo Árvore Binária de Busca (BST) com RA: 2403041\n");

        for (int valor : ra)
            arvore.inserir(valor);

        System.out.println("Raiz da árvore: " + arvore.getRaizValor());
        arvore.mostrarFolhas();
        System.out.println("Altura da árvore: " + arvore.altura());
        arvore.emOrdem();
    }
}
