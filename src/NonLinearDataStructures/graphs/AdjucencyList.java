package NonLinearDataStructures.graphs;

import java.util.*;

public class AdjucencyList {
    private class Node {
        private String label;

        public Node(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private Map<String, Node> entries = new HashMap<>();//acount
    private final Map<Node,List<Node>>adjacencyList= new HashMap<>();//list of friends in the account

    public void addNode(String label) {
        Node value = new Node(label);
        entries.putIfAbsent(label, value);
       adjacencyList.putIfAbsent(value,new LinkedList<>());
    }

    public void removeNode(String label) {
        var entry = entries.get(label);
        if (entry == null) throw new IllegalArgumentException("");
        for (var node:adjacencyList.keySet())
             adjacencyList.get(node).remove(entry);

        adjacencyList.remove(entry);
        entries.remove(entry);
    }
    public void addEdge (String from ,String to){
        var fromNode = entries.get(from);
        var toNode = entries.get(to);
        if (fromNode ==null || toNode==null) return;
        adjacencyList.get(fromNode).add(toNode);
    }
    public void removeEdge (String from ,String to){
        var fromNode = entries.get(from);
        var toNode = entries.get(to);
        if (fromNode ==null || toNode==null) return;
        var list= adjacencyList.get(fromNode);
        for (var value:list)
            list.remove(toNode);

    }
    public void depthFirstTraversalRecursive(String startNode){
        Set<Node>set= new HashSet<>();
        var node =entries.get(startNode);
        if (node==null)return;
        depthFirstTraversalRecursive(node,set);
    }
    private void depthFirstTraversalRecursive(Node startNode, Set<Node>visited){
        System.out.println(startNode.label);
            visited.add(startNode);
        for (var node:adjacencyList.get(startNode)){
            if (visited.contains(node))continue;
            depthFirstTraversalRecursive(node,visited);
        }
    }
    public void depthFirstTraversalIterative(String startNode){
        Stack<Node>callStack = new Stack<>();
        Set<Node>visited = new HashSet<>();
        var node =entries.get(startNode);
        if (node==null)return;
        callStack.push(node);
        while (!callStack.isEmpty()){
            var current =callStack.pop();
            if (visited.contains(current))continue;
            System.out.println(current.label);
            visited.add(current);
            for (var neighbour:adjacencyList.get(current)) {
                if (!visited.contains(neighbour))
                    callStack.add(neighbour);
            }
        }

    }
    public void breadthFirstTraversalIterative(String startNode){
        Queue<Node>queue = new ArrayDeque<>();
        Set<Node>visited = new HashSet<>();
        var node =entries.get(startNode);
        if (node==null)return;
        queue.add(node);
        while (!queue.isEmpty()){
            var current=queue.remove();
            if (visited.contains(current))continue;
            System.out.println(current.label);
            visited.add(current);
            for (var neighbour:adjacencyList.get(current)){
                if (!visited.contains(neighbour))
                    queue.add(neighbour);
            }
        }
    }
    public List<String> topologicalSort() {
        List<String> list = new ArrayList<>();
        Stack<Node>stack = new Stack<>();
        Set<Node>visited = new HashSet<>();
        for (var node : entries.values()) {
            topologicalSort(node,visited,stack);
        }
        while (!stack.isEmpty()) {
            list.add(stack.pop().label);
        }
        return list;
    }
    private void topologicalSort(Node node, Set<Node>visited,Stack<Node>stack ){
        /***
         * pick any node and do depth first traversal on that node when you reach those nodes that doesnt has any outgoing edges you stop there and
         * push them on to the stack anc come back to its parents at end of it after visiting all nodes then our stack will be ready we populate it and
         * add it on the list
         */

        if (visited.contains(node))return;

        visited.add(node);
        for (var neighbour:adjacencyList.get(node)){
            if (!visited.contains(neighbour))
                topologicalSort(neighbour,visited,stack);
            visited.add(neighbour);
        }
        stack.push(node);
    }
    public boolean hasCycle(){
        Set<Node>visiting= new HashSet<>();
        Set<Node>visited = new HashSet<>();
        Set<Node> all = new HashSet<>(entries.values());
        while (!all.isEmpty()){
            var node=all.iterator().next();
          if (hasCycle(node,visiting,visited,all))
              return true;
        }
        return false;
    }
    private boolean hasCycle(Node root,Set<Node>visiting,Set<Node>visited,Set<Node> all ){
        /**
         * the algo of detecting a cycle in a graph is we add all the nodes in the graph into a set (all) and from this set we pick any node and visit it
         * we do a depth first traversal on this node i.e visiting all of its children when we get to a node that doesnt has any children we push it to visited
         * set and returen back to its parent and we visit other children so when we find a node that is still being visited hence we have a cycle otherwise
         * if all the nodes are marked visited then we dont have the cycle.
         */
        all.remove(root);
        visiting.add(root);

        for (var neighbour:adjacencyList.get(root)){
            if (visited.contains(neighbour))continue;

            if (visiting.contains(neighbour))return true;
            if (hasCycle(neighbour,visiting,visited,all))//depth first traversal
                return true;
        }
        visiting.remove(root);
        visited.add(root);
        return false;
    }
    public void print(){
        for(var source:adjacencyList.keySet()){
            var target =adjacencyList.get(source);

                System.out.println(source +"is connected to"+ target);
        }
    }

}
