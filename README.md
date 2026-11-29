## Contrato da classe Forma

### Classes
| Classe | Papel |
|--------|-------|
| `Forma` | classe abstrata, mãe de todas as formas |
| `Circulo`, `Quadrado`, `Triangulo` | estendem `Forma` |
| `TipoForma` | enum com os tipos de forma; cada um sabe criar a sua (`criar(x, y, tamanho)`) |
| `PainelDesenho` | estende `JPanel`, guarda e desenha as formas |
| `JanelaPrincipal` | estende `JFrame`, monta a tela com os botões e o painel |
| `App` | só tem o `main`, que cria a `JanelaPrincipal` |

### Forma (abstrata, implementa `Comparable<Forma>`)
**Atributos**
- `protected int x` e `protected int y`: canto superior esquerdo da forma na tela
- `protected Color cor`: cor de preenchimento da forma

**Construtor**
- `Forma(int x, int y)`

**Métodos**
- `int getX()` e `int getY()`
- `abstract double calcularArea()`: cada forma calcula a sua
- `abstract int getTamanho()`: largura que a forma ocupa na tela (diâmetro ou lado),
  usada pelo painel para sortear uma posição que caiba na tela
- `abstract void desenhar(Graphics g)`: cada forma sabe se desenhar
- `int compareTo(Forma outra)`: compara as formas pela área

### Filhas
| Classe | Atributo próprio | Construtor |
|--------|------------------|------------|
| `Circulo` | `private int raio` | `Circulo(int x, int y, int raio)` |
| `Quadrado` | `private int lado` | `Quadrado(int x, int y, int lado)` |
| `Triangulo` (equilátero) | `private int lado` | `Triangulo(int x, int y, int lado)` |

### PainelDesenho
- `private ArrayList<Forma> formas`
- `public void addForma(Forma forma)`: adiciona, ordena pela área (maior primeiro, para as pequenas ficarem por cima) e pede o redesenho
- `public void addFormaAleatoria()`: cria a forma selecionada num lugar aleatório (botões)
- clicar no painel cria uma forma de tamanho padrão no ponto clicado; arrastar define a posição e o tamanho

### Funcionalidade adicional
- escolha da cor das formas: o botão **COR** abre uma janelinha com as cores primárias (vermelho, amarelo e azul)
- desenho com o mouse: clique ou arraste na tela para posicionar e dimensionar a forma
- botão **LIMPAR** apaga todas as formas
- `paintComponent(Graphics g)` sobrescrito: percorre a lista e chama `desenhar(g)` em cada forma
