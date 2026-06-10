<img src="imgs/UNIFOR_logo1b.png" width="400" alt="UNIFOR Logo">

# 🗺️ Trabalho Prático 3 - School Dance (Grupo C)
Disciplina: Resolução de Problemas com Grafos

Orientador: Prof. Me Ricardo Carubbi

Instituição: Universidade de Fortaleza (UNIFOR)

Autores: Pedro Kauã Vasconcelos, Eduardo Suaki e Robson Santos

---
## 📌 Sobre o Projeto
Este repositório contém a implementação em **Java** do Trabalho Prático 3 da disciplina de **Resolução de Problemas com Grafos**.

O objetivo central do projeto é resolver o problema **School Dance (CSES 1696)**, que consiste em encontrar o emparelhamento bipartido máximo entre um conjunto de meninos e um conjunto de meninas. O desafio reside em determinar a quantidade máxima de casais únicos que podem ser formados simultaneamente para o baile, respeitando as restrições de afinidade, e listar quais duplas compõem essa solução ótima.

O algoritmo implementado:
1. Lê a quantidade de meninos ($n$), meninas ($m$) e pares potenciais ($k$).
2. Constrói uma rede de fluxo direcionada (`FlowNetwork`) contendo nós dedicados para os meninos, as meninas, uma origem artificial ($S$) e um sorvedouro artificial ($T$).
3. Cria arestas de capacidade unitária ($1$) ligando a origem $S$ a todos os meninos, e de todas as meninas para o sorvedouro $T$.
4. Estabelece arestas de capacidade unitária direcionadas dos meninos para as meninas correspondentes a cada par de afinidade informado.
5. Executa o método clássico de **Ford-Fulkerson** utilizando Busca em Profundidade (**DFS**) para encontrar caminhos aumentantes no grafo residual de forma recursiva.
6. Recupera e exibe o fluxo máximo (número de pares) e identifica as duplas formadas rastreando as arestas entre meninos e meninas que mantiveram o fluxo saturado em $1$.

## 🧠 Modelagem e Estratégia Algorítmica

Para mapear o problema de emparelhamento bipartido em uma rede de fluxo convencional, o grafo foi estruturado da seguinte forma:
* **Vértices**: O total de nós é $n + m + 2$, indexados sequencialmente para evitar colisões:
    * ID $0$: Origem artificial ($S$).
    * IDs de $1$ a $n$: Representam os meninos.
    * IDs de $n + 1$ a $n + m$: Representam as meninas (mapeadas somando $n$ ao seu identificador original).
    * ID $n + m + 1$: Sorvedouro artificial ($T$).
* **Arestas**: As restrições de conexões e direcionamentos são expressas por:
    * Arestas de $S \to$ Menino $i$: Permite que o fluxo entre na rede por cada indivíduo masculino.
    * Arestas de Menino $a \to$ Menina $b$: Representam os caminhos de dança viáveis informados pela entrada.
    * Arestas de Menina $j \to T$: Conduzem o fluxo final da rede em direção ao sorvedouro.
* **Capacidades**: Todas as arestas inseridas na rede possuem **capacidade estritamente igual a 1**. Essa uniformidade unitária é o pilar que garante as restrições do enunciado: nenhuma pessoa pode dançar mais de uma vez, pois qualquer unidade de fluxo que passe por um vértice satura completamente suas arestas de entrada ou saída correspondentes.

## 📔 O Papel do Grafo Residual e DFS

O motor da solução baseia-se na busca exaustiva por caminhos aumentantes através do grafo residual utilizando a **Busca em Profundidade (DFS)**.

* **Exploração Recursiva**: A DFS mergulha na malha de adjacências procurando uma rota viável entre a origem $S$ e o sorvedouro $T$ que possua capacidade residual positiva.
* **Arestas Reversas e Correção Dinâmica**: O uso de caminhos baseados em DFS puro pode realizar escolhas iniciais "gananciosas" que inviabilizariam uma combinação global melhor. É aqui que entra o papel fundamental do grafo residual e das arestas reversas: sempre que um caminho aumentante é estabelecido, o fluxo da aresta direta aumenta, enquanto a capacidade da sua aresta reversa correspondente ganha o mesmo incremento. Isso permite que buscas em profundidade subsequentes utilizem essas arestas reversas para "devolver" fluxos previamente alocados, alterando dinamicamente pares antigos para acomodar novas conexões e assegurar a otimalidade global ao término da execução.

## 📁 Estrutura do Projeto
O repositório está organizado de forma autocontida, atendendo rigorosamente aos critérios de entrega estabelecidos:

Saída de códigoArquivo README.md gerado com sucesso!

```text
T3/
├── README.md
├── acompanhamento/
│   └── acompanhamento.md               # Roteiro e resolução manual da atividade em sala
├── accepted/
│   └── accepted.png             # Comprovante de aprovação da submissão no CSES
├── apresentation/
│   └── apresentation.pdf         # Slides utilizados na defesa em sala
└── src/
    └── Main.java                # Código-fonte principal com a solução em Java
```
## 💻 Compilação
Certifique-se de possuir o Java Development Kit (JDK) devidamente instalado e configurado no seu ambiente. 
Acesse o diretório src/ via terminal e execute o comando abaixo para compilar a solução:
```bash
javac Main.java
```
## 🚀 Execução
Execute a aplicação direcionando a entrada de dados desejada diretamente no console ou terminal de execução:
```bash
java Main
```

Exemplo de Entrada (Cenário do CSES):
```
3 2 4
1 1
1 2
2 1
3 1
```
Saída Gerada Correspondente:
```
2
1 2
3 1
```

## 📊 Análise de Complexidade
* Tempo: $O(E \cdot F)$, onde $E$ corresponde ao número total de arestas na rede residual ($E = n + m + k$) e $F$ é o valor do fluxo máximo obtido. 
Em redes de emparelhamento bipartido com capacidades unitárias, o fluxo máximo está limitado superiormente pelo menor lado do conjunto de vértices, isto é, 
$F \le \min(n, m)$. Como $n, m \le 500$, o valor de $F$ nunca ultrapassa $500$. Dessa forma, a complexidade temporal na pior das hipóteses estabiliza-se 
em $O((n + m + k) \cdot \min(n, m))$, processando instantaneamente e garantindo uma execução em milissegundos nas plataformas de juízes online.
* Espaço: $O(V + E)$ para manter a estrutura de dados da FlowNetwork através de listas de adjacência dinâmicas (com instâncias de FlowEdge), 
associado a um custo de $O(V)$ de memória para os arrays de controle de visitação (marked), referenciamento de caminhos (edgeTo) 
e a profundidade máxima alcançada pela pilha de execução do método recursivo da DFS.

## 🤓 Casos Especiais
* Ausência de Conexões Válidas (k = 0): Caso a entrada não forneça nenhuma afinidade entre meninos e meninas, nenhuma aresta intermediária é criada. 
O algoritmo da DFS falha logo no primeiro passo e retorna corretamente o fluxo máximo igual a $0$.
* Pares Redundantes ou Duplicados: Se a entrada listar o mesmo par de interesse múltiplas vezes, o grafo residual gerencia a restrição por meio da 
capacidade unitária da aresta individual, impedindo que fluxos duplicados inflem erroneamente o número máximo de casais formados.
* Desbalanceamento Populacional: Cenários com uma quantidade massiva de meninos para pouquíssimas meninas (ou o oposto) são mitigados nativamente pelos 
gargalos unitários das arestas conectadas aos nós artificiais $S$ e $T$, limitando o escoamento do fluxo de forma correta e automática.

## ✅ Comprovante de Accepted
Abaixo está anexada a evidência de sucesso e validação do algoritmo com veredito Accepted obtido diretamente na plataforma internacional do 
CSES Problem Set para o problema School Dance:
![accepted.png](accepted/accepted.png)