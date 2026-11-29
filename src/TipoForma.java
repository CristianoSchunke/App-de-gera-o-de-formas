/**
 * Os tipos de forma que o usuário pode escolher nos botões.
 * Cada tipo sabe criar a sua forma a partir de uma posição e de um tamanho
 * (a largura que ela ocupa na tela), assim o resto do código não precisa
 * de um if/switch para cada forma.
 */
public enum TipoForma {

    CIRCULO("CÍRCULO") {
        @Override
        public Forma criar(int x, int y, int tamanho) {
            return new Circulo(x, y, tamanho / 2);
        }
    },

    QUADRADO("QUADRADO") {
        @Override
        public Forma criar(int x, int y, int tamanho) {
            return new Quadrado(x, y, tamanho);
        }
    },

    TRIANGULO("TRIÂNGULO") {
        @Override
        public Forma criar(int x, int y, int tamanho) {
            return new Triangulo(x, y, tamanho);
        }
    };

    private final String nome;

    TipoForma(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract Forma criar(int x, int y, int tamanho);
}
