import java.util.*;

public class WeightedGraph<T> {
    private final boolean undirected;
    private final Map<T, Vertex<T>> map = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(T v) {
        if (hasVertex(v))
            return;
        map.put(v, new Vertex<>(v));
    }

    public void addEdge(T source, T dest, double weight) {
        if (!hasVertex(source))
            addVertex(source);

        if (!hasVertex(dest))
            addVertex(dest);

        if (hasEdge(source, dest) || source.equals(dest))
            return;

        Vertex<T> sourceVertex = map.get(source);
        Vertex<T> destVertex = map.get(dest);

        sourceVertex.addAdjacentVertex(destVertex, weight);

        if (undirected) {
            destVertex.addAdjacentVertex(sourceVertex, weight);
        }
    }

    public int getVerticesCount() {
        return map.size();
    }

    public int getEdgesCount() {
        int count = 0;
        for (T v : map.keySet()) {
            count += map.get(v).getAdjacentVertices().size();
        }

        if (undirected)
            count /= 2;

        return count;
    }

    public boolean hasVertex(T v) {
        return map.containsKey(v);
    }

    public boolean hasEdge(T source, T dest) {
        if (!hasVertex(source) || !hasVertex(dest)) return false;
        return map.get(source).getAdjacentVertices().containsKey(map.get(dest));
    }

    public List<T> adjacencyList(T v) {
        if (!hasVertex(v)) return null;

        List<T> list = new LinkedList<>();
        for (Vertex<T> neighbor : map.get(v).getAdjacentVertices().keySet()) {
            list.add(neighbor.getData());
        }
        return list;
    }

    public double getWeight(T source, T dest) {
        if (!hasEdge(source, dest)) throw new RuntimeException("Edge not found!");
        return map.get(source).getAdjacentVertices().get(map.get(dest));
    }
}