package Graphs;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.LinkedList; //You can use a LinkedList or ArrayList, each with downsides vs upsides.
import java.util.Set;
import java.util.HashSet;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Deque;


public class Graph {
    private Map<String, List<String>> adjList;

    public Graph() {
        adjList = new HashMap<String, List<String>>();
    }

    public void addVertex(String vertex) {
        adjList.putIfAbsent(vertex, new LinkedList<String>());
    }
    
    public void addEdge(String vertexSource, String vertexDestination) {
        addVertex(vertexSource);
        addVertex(vertexDestination);

        adjList.get(vertexSource).add(vertexDestination);
        adjList.get(vertexDestination).add(vertexSource);
    }

    public boolean hasVertex(String vertex) {
        return adjList.containsKey(vertex);
    }

    public boolean hasEdge(String vertexSource, String vertexDestination) {
        if(hasVertex(vertexSource)&&hasVertex(vertexDestination)) {
            return adjList.get(vertexSource).contains(vertexDestination);
        }
        return false;
    }

    public List<String> bfs(String vertexSource) {
        List<String> vertexOrder = new LinkedList<String>();
        Set<String> vertexVisited = new HashSet<String>();
        Queue<String> queue = new LinkedList<>(); //LinkedList, ArrayDeque, PriorityQueue;

        vertexVisited.add(vertexSource);
        queue.add(vertexSource);

        while(! queue.isEmpty()) {
            String currentVertex = queue.remove();
            //Do something to currentVertex here, such as change.

            vertexOrder.add(currentVertex); //Logic goal - collect order that we visited.
            for(String adjVertex: adjList.get(currentVertex)){
                if(! vertexVisited.contains(adjVertex)) {
                    vertexVisited.add(adjVertex);
                    queue.add(adjVertex);
                }
            }
        }
        return vertexOrder;
    }
    //Becomes out of order.
    public List<String> dfs(String vertexSource) {
        List<String> vertexOrder = new LinkedList<String>();
        Set<String> visited = new HashSet<String>();
        Deque<String> stack = new ArrayDeque<>();

        stack.push(vertexSource);
        while(! stack.isEmpty()) {
            String currentVertex = stack.pop();
            if(! visited.contains(currentVertex)) {
                visited.add(currentVertex);

                //Add logic here for goal.
                vertexOrder.add(currentVertex);

                for(String adjVertex : adjList.get(currentVertex)) {
                    if(! visited.contains(adjVertex)) {
                        stack.push(adjVertex);
                    }
                }
            }
        }

        return vertexOrder;
    }

    public List<String> dfsRecur(String vertexSource) {
        List<String> vertexOrder = new LinkedList<String>();
        Set<String> visited = new HashSet<String>();
        //go to recursive algorithm>
        dfsRecurHelper(vertexSource, visited, vertexOrder);

        return vertexOrder;
    }

    //Stays in order.
    private void dfsRecurHelper(String currentVertex, Set<String> visited, List<String> vertexOrder) {
        visited.add(currentVertex);
        //Logic here
        vertexOrder.add(currentVertex);
        for(String adjVertex: adjList.get(currentVertex)) {
            if(! visited.contains(adjVertex)) {
                dfsRecurHelper(adjVertex, visited, vertexOrder);
            }
        }
    }
}
