import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

  // 1. Aresta de Fluxo simplificada (sem tratamentos de erro)
  static class FlowEdge {
    private final int v;             // origem
    private final int w;             // destino
    private final int capacity;      // capacidade
    private int flow;                // fluxo atual

    public FlowEdge(int v, int w, int capacity) {
      this.v = v;
      this.w = w;
      this.capacity = capacity;
      this.flow = 0;
    }

    public int from() { return v; }
    public int to() { return w; }
    public int flow() { return flow; }

    public int other(int vertex) {
      return vertex == v ? w : v;
    }

    public int residualCapacityTo(int vertex) {
      return vertex == v ? flow : capacity - flow;
    }

    public void addResidualFlowTo(int vertex, int delta) {
      if (vertex == v) flow -= delta;
      else flow += delta;
    }
  }

  // 2. Rede de Fluxo
  static class FlowNetwork {
    private final int V;
    private final List<FlowEdge>[] adj;

    @SuppressWarnings("unchecked")
    public FlowNetwork(int V) {
      this.V = V;
      adj = (List<FlowEdge>[]) new List[V];
      for (int v = 0; v < V; v++) {
        adj[v] = new ArrayList<>();
      }
    }

    public int V() { return V; }

    public void addEdge(FlowEdge e) {
      int v = e.from();
      int w = e.to();
      adj[v].add(e);
      adj[w].add(e); // Adiciona na lista de ambos para o grafo residual
    }

    public Iterable<FlowEdge> adj(int v) {
      return adj[v];
    }
  }

  // 3. Algoritmo de Ford-Fulkerson clássico (com DFS)
  static class FordFulkerson {
    private boolean[] marked;
    private FlowEdge[] edgeTo;
    private int value;

    public FordFulkerson(FlowNetwork G, int s, int t) {
      value = 0;
      while (hasAugmentingPath(G, s, t)) {
        int bottle = Integer.MAX_VALUE;

        for (int v = t; v != s; v = edgeTo[v].other(v)) {
          bottle = Math.min(bottle, edgeTo[v].residualCapacityTo(v));
        }

        for (int v = t; v != s; v = edgeTo[v].other(v)) {
          edgeTo[v].addResidualFlowTo(v, bottle);
        }
        value += bottle;
      }
    }

    public int value() {
      return value;
    }

    private boolean hasAugmentingPath(FlowNetwork G, int s, int t) {
      edgeTo = new FlowEdge[G.V()];
      marked = new boolean[G.V()];
      return dfs(G, s, t);
    }

    // Busca em Profundidade (DFS)
    private boolean dfs(FlowNetwork G, int v, int t) {
      marked[v] = true;

      if (v == t) return true;

      for (FlowEdge e : G.adj(v)) {
        int w = e.other(v);

        if (e.residualCapacityTo(w) > 0 && !marked[w]) {
          edgeTo[w] = e;

          if (dfs(G, w, t)) {
            return true;
          }
        }
      }
      return false;
    }
  }

  // 4. Main
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    if (!scanner.hasNextInt()) return;

    int n = scanner.nextInt(); // meninos
    int m = scanner.nextInt(); // meninas
    int k = scanner.nextInt(); // conexões

    int numVertices = n + m + 2;
    int S = 0;
    int T = numVertices - 1;

    FlowNetwork G = new FlowNetwork(numVertices);

    for (int i = 1; i <= n; i++) {
      G.addEdge(new FlowEdge(S, i, 1));
    }

    for (int j = 1; j <= m; j++) {
      G.addEdge(new FlowEdge(n + j, T, 1));
    }

    for (int i = 0; i < k; i++) {
      int menino = scanner.nextInt();
      int menina = scanner.nextInt();
      G.addEdge(new FlowEdge(menino, n + menina, 1));
    }

    scanner.close();

    // Executa o fluxo máximo
    FordFulkerson maxFlow = new FordFulkerson(G, S, T);

    // Imprime o valor máximo
    System.out.println(maxFlow.value());

    // Recupera os pares formados
    for (int v = 1; v <= n; v++) {
      for (FlowEdge e : G.adj(v)) {
        if (e.from() == v && e.to() != S && e.flow() == 1) {
          int menino = e.from();
          int menina = e.to() - n;
          System.out.println(menino + " " + menina);
        }
      }
    }
  }
}