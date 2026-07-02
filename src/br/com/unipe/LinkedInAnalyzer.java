package br.com.unipe;
import java.util.*;

public class LinkedInAnalyzer {
    private final Grafo grafo;

    // Missão 1
    // guarda essa instância para que as outras missões possam usá-la.
    public LinkedInAnalyzer(Grafo grafo) {
        this.grafo = grafo;
    }


    // Missão 2
    public Map<String, Integer> sugerirConexoes(String nomePessoa) {
        // busca o vertice pedido, não encontrar retorna um mapa vazio
        Vertice usuario = grafo.encontraVertice(nomePessoa).orElse(null);
        if (usuario == null) return Collections.emptyMap();

        // pega a lista de amigos diretos (1 grau)
        List<Vertice> amigosDiretos = usuario.getAdjacencias();
        Map<String, Integer> contagemAmigosEmComum = new HashMap<>();

        // navega pelos amigos diretos
        for (Vertice amigo : amigosDiretos) {
            // olha os amigos desse amigo (que seriam o 2 grau)
            for (Vertice amigoDoAmigo : amigo.getAdjacencias()) {

                // garante que não vai sugerir o proprio usuario ou um dos amigos diretos dele
                if (!amigoDoAmigo.equals(usuario) && !amigosDiretos.contains(amigoDoAmigo)) {
                    String nomeSugerido = amigoDoAmigo.getNome();
                    // adiciona +1 na contagem de amigos em comum para essa pessoa sugerida
                    contagemAmigosEmComum.put(nomeSugerido, contagemAmigosEmComum.getOrDefault(nomeSugerido, 0) + 1);
                }
            }
        }

       // deixa a lista em ordem (quem tem mais amigos em comum no topo)
        List<Map.Entry<String, Integer>> listaParaOrdenar = new ArrayList<>(contagemAmigosEmComum.entrySet());
        listaParaOrdenar.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // coloca o resultado ordenado no LinkedHashMap e retorna
        Map<String, Integer> resultadoOrdenado = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entrada : listaParaOrdenar) {
            resultadoOrdenado.put(entrada.getKey(), entrada.getValue());
        }

        return resultadoOrdenado;
    }

    // Missão 3
    public int calcularGrauSeparacao(String origem, String destino) {
        //se a origem for o destino, acaba aqui
        if (origem.equalsIgnoreCase(destino)) return 0;

        //procura se a origem e o destino existem
        Vertice vOrigem = grafo.encontraVertice(origem).orElse(null);
        Vertice vDestino = grafo.encontraVertice(destino).orElse(null);

        if (vOrigem == null || vDestino == null) return -1;

        //estrutura do bfs
        Queue<Vertice> fila = new LinkedList<>();
        Map<Vertice, Integer> passosAteOVertice = new HashMap<>();
        Set<Vertice> visitados = new HashSet<>();

        //começa tudo: coloca o vertice, define distancia até ele mesmo e marca como visitado
        fila.add(vOrigem);
        passosAteOVertice.put(vOrigem, 0);
        visitados.add(vOrigem);

        //loop da busca
        while (!fila.isEmpty()) {
            Vertice atual = fila.poll();
            int passosAtuais = passosAteOVertice.get(atual); // descobre os passos para chegar até a pessoa atual

            //se achar o destino, retorna o metodo dos passos
            if (atual.equals(vDestino)) {
                return passosAtuais;
            }

            //se não achou o destino, então olha os amigos diretos da pessoa atual
            for (Vertice vizinho : atual.getAdjacencias()) {
                if (!visitados.contains(vizinho)) {
                    visitados.add(vizinho);
                    passosAteOVertice.put(vizinho, passosAtuais + 1);
                    fila.add(vizinho);
                }
            }
        }

        return -1; //se a fila acabar e não achar nenhuma conexao, então são isolados
    }
    // Missão 4
    //o dijkstra é usado aqui, dentro dele é feito o calculo e se os perfis forem inalcançaveis retorna -1
    public Grafo.ResultadoDijkstra obterRotaMaiorAfinidade(String origem, String destino) {
        return grafo.executaDijkstra(origem, destino); // o record já vai retornar tudo bonitinho
    }

    // Missão 5
    //usando bfs, cria uma lista com outras sub listas dentro
    public List<List<String>> mapearSubRedes() {
        List<List<String>> todasAsSubRedes = new ArrayList<>(); //guarda o resultado final
        Set<Vertice> visitados = new HashSet<>(); //guarda os visitados

        //passa pelo grafo inteiro
        for (Vertice v : grafo.getVertices()) {
            //caso ainda tenha algum vertice não visitado
            if (!visitados.contains(v)) {
                //bfs
                List<String> subRedeAtual = new ArrayList<>();
                Queue<Vertice> fila = new LinkedList<>();
                //começa com o vertice inicial, coloca na fila e marca como visitado
                fila.add(v);
                visitados.add(v);

                //loop para percorrer todos os vertices
                while (!fila.isEmpty()) {
                    Vertice atual = fila.poll(); //remove da fila quem já foi pego
                    subRedeAtual.add(atual.getNome()); //adiciona na sub rede e guarda o nome

                    //vê os vizinhos do vertice
                    for (Vertice vizinho : atual.getAdjacencias()) {
                        if (!visitados.contains(vizinho)) { //para não repetir um já visitado
                            visitados.add(vizinho); //marca
                            fila.add(vizinho); //adiciona
                        }
                    }
                }
                //fim do bfs
                todasAsSubRedes.add(subRedeAtual);
            }
        }
        return todasAsSubRedes;
    }

}
