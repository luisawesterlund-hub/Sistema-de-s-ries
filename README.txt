SISTEMA DE GERENCIAMENTO E ORGANIZAÇÃO DE SÉRIES
================================================

O projeto foi desenvolvido em Java e utiliza:
- Pilha encadeada: estrutura principal para armazenar as séries.
- Merge Sort: algoritmo utilizado para ordenar as séries pela nota, da maior para a menor.

ARQUIVOS
--------
Main.java                Menu principal do sistema.
Serie.java               Classe com os dados de cada série.
No.java                  Nó utilizado na pilha encadeada.
Pilha.java               Implementação da estrutura de pilha.
MergeSort.java           Implementação do algoritmo Merge Sort.
GerenciadorSeries.java   Operações de cadastro, consulta, remoção e ordenação.

COMO EXECUTAR
-------------
1. Abra a pasta SistemaSeries no VS Code.
2. Abra o terminal dentro dessa pasta.
3. Execute: javac *.java
4. Depois execute: java Main

Também é possível abrir o arquivo Main.java no VS Code e clicar em Run,
desde que a extensão de Java esteja instalada.

COMO FUNCIONA
-------------
A pilha segue a lógica LIFO (Last In, First Out): a última série cadastrada
é a primeira a ser removida. O método push adiciona uma série no topo,
pop remove a série do topo e peek consulta a série do topo sem removê-la.

O Merge Sort divide a lista de séries em partes menores, ordena essas partes
e depois as intercala. Neste projeto, a ordenação é feita pela nota, em
ordem decrescente. Para não alterar a pilha, o sistema ordena uma cópia
dos dados.

TESTE SUGERIDO
--------------
Cadastre, por exemplo:
- Stranger Things, nota 9.5
- Bridgerton, nota 8.5
- Dark, nota 9.0
- The Office, nota 9.2

Ao escolher a opção 6, a ordem esperada será:
1. Stranger Things - 9.5
2. The Office - 9.2
3. Dark - 9.0
4. Bridgerton - 8.5

OBSERVAÇÃO
----------
Todos os arquivos .java devem permanecer na mesma pasta. Não é necessário
criar um package para executar esta versão.
