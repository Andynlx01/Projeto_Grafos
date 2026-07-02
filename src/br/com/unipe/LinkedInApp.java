package br.com.unipe;

import java.util.List;
import java.util.Map;

public class LinkedInApp {
    public static void main(String[] args) {
        //cria um grafo Não-Direcionado e Ponderado
        Grafo redeSocial = new Grafo(false, true);

        //rede principal
        redeSocial.adicionaVertices("Ana", "Bruno", "Carlos", "Daniela", "Eduardo", "Fernanda");
        //sub rede 1
        redeSocial.adicionaVertices("Gabriel", "Hugo");
        //sub rede 2
        redeSocial.adicionaVertices("Igor", "Juliana");

        //cadastro de afinidade
        redeSocial.addAresta("A-B", "Ana", "Bruno", 1);
        redeSocial.addAresta("A-C", "Ana", "Carlos", 2);
        redeSocial.addAresta("A-D", "Ana", "Daniela", 8);
        redeSocial.addAresta("B-E", "Bruno", "Eduardo", 1);
        redeSocial.addAresta("C-E", "Carlos", "Eduardo", 1);
        redeSocial.addAresta("D-F", "Daniela", "Fernanda", 5);
        redeSocial.addAresta("E-F", "Eduardo", "Fernanda", 1);
        redeSocial.addAresta("G-H", "Gabriel", "Hugo", 1);
        redeSocial.addAresta("I-J", "Igor", "Juliana", 1);

        //inicializa o cerebro de tudo (LinkedInAnalyzer)
        LinkedInAnalyzer analyzer = new LinkedInAnalyzer(redeSocial);

        System.out.println("\t TESTE DAS MISSÕES");

        //teste missao 2
        System.out.println("\nMissão 2: Sugestões de conexões para Ana (Amigos de 2º Grau)\n");
        Map<String, Integer> sugestoes = analyzer.sugerirConexoes("Ana"); //chama o metodo de sugestões
        if (sugestoes.isEmpty()) {
            System.out.println(" -> Nenhuma sugestão encontrada.");
        } else {
            sugestoes.forEach((nome, emComum) -> //procura se tem sugestões
                    System.out.println(" -> " + nome + " (" + emComum + " amigo(s) em comum)"));
        }

        //teste de missao 3
        System.out.println("\nMissão 3: Grau de separação\n");
        int passos = analyzer.calcularGrauSeparacao("Ana", "Fernanda"); //chama o metodo
        System.out.println(" -> Passos entre Ana e Fernanda: " + passos);

        //teste de missao 4
        System.out.println("\nMissão 4: Rota de maior afinidade entre Ana e Fernanda\n");
        var rota = analyzer.obterRotaMaiorAfinidade("Ana", "Fernanda"); //chama o metodo
        System.out.println(" -> Custo : " + rota.custo()); //peso total
        System.out.println(" -> Caminho percorrido: " + rota.caminho()); //lista ordenada

        //teste de missao 5
        System.out.println("\nMissão 5: Mapeamento de grupos isolados");
        List<List<String>> subRedes = analyzer.mapearSubRedes(); //chama o metodo
        for (int i = 0; i < subRedes.size(); i++) { //for passando por todas listas que existirem
            System.out.println(" -> Grupo " + (i + 1) + ": " + subRedes.get(i));
        }

    }
}