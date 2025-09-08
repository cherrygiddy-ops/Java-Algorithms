package NonLinearDataStructures.weightedGraph;

import java.util.*;

public class WeightedGraph {
    private class  Node{
        private String label;
        private List<Edge>edges = new LinkedList<>();

        public Node(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }

        public void addEdge(Node to,int weight){
            edges.add(new Edge(this,to,weight));
        }
        public List<Edge> getEdges() {
            return edges;
        }
    }
    private class Edge{
        private final Node fromNode;
        private final Node toNode;
        private final int weight;

        public Edge(Node fromNode, Node toNode, int weight) {
            this.fromNode = fromNode;
            this.toNode = toNode;
            this.weight = weight;
        }

        @Override
        public String toString() {
            return fromNode +"->" +toNode;
        }
    }
    private final Map<String,Node>nodes = new HashMap<>();


    public void addNode(String label){
        nodes.putIfAbsent(label,new Node(label));
    }
    public void addEdge(String from,String to,int weight){
        var fromNode = nodes.get(from);
        var toNode = nodes.get(to);
        if (fromNode == null || toNode==null)return;

        fromNode.addEdge(toNode,weight);
        toNode.addEdge(fromNode,weight);
    }
    private class NodeEntry{
        private Node node;
        private int priority;

        public NodeEntry(Node node, int priority) {
            this.node = node;
            this.priority = priority;
        }
    }
    public int getShortestDistance(String startPoint,String toPoint){
        /**
         * the algo for finding the shortest is first generate a table of info thats nodes,distance,previous then find the shortest distance from
         * start node to any other node and update the table as we are going down the graph we are using breadth first traversal with priority queue
         * when down getting distance from starNode to any other node then table will be generated
         */
          var startNode = nodes.get(startPoint);
          var endNode = nodes.get(toPoint);
          if (startNode==null || endNode ==null)return 0;
          Set<Node>visited = new HashSet<>();
          Map<Node,Integer>distance = new HashMap<>();
          Queue<NodeEntry>queue = new PriorityQueue<>(Comparator.comparingInt(ne->ne.priority));
          queue.add(new NodeEntry(startNode,0));
          for (var node:nodes.values())
              distance.put(node,Integer.MAX_VALUE);
          distance.replace(startNode,0);
          while (!queue.isEmpty()){
              var current =queue.remove().node;
              if (visited.contains(current))continue;
              visited.add(current);

              for (var neighbour:current.getEdges()){
                  if (visited.contains(neighbour.toNode))continue;

                  var newDistance = distance.get(current)+ neighbour.weight;
                  if (newDistance <distance.get(neighbour.toNode)){
                      distance.replace(neighbour.toNode,newDistance);
                      queue.add(new NodeEntry(neighbour.toNode,newDistance));
                  }
              }
          }
        return distance.get(endNode);
    }

    public Path getShortestPath(String startPoint,String toPoint){
        /**
         * USE THE SAME ALGO FOR FINDING THE SHORTEST DISTANCE BUT WITH FEW CHANGES JUST ADD PREVIOUS(PARENT) HASHTABLES TO KEEP TRACK OF ITS PARENTS
         * THEN AFTER THAT WE USE STACK TO CONSTRUCT THE PATH I.E WE START FROM TONODE AND PUSH IT ON TO THE STACK
         * AND WE GO TO PREVIOUS HASHTABLES AND GET PREVIOUS OF THE ENDNODE AND AS LONG AS THIS PREVIOUS STACK IS NOT EMPTY WE GO UPTO TO THE STACK
         * CONSTRUCTING PATH WHILE UPDATING PREVIOUS NODES AND FINNALY WE ITERATE OVER THE STACK BY POPING ITEMS HENCE WE HAVE A PATH
         */

        var startNode = nodes.get(startPoint);
        var endNode = nodes.get(toPoint);
        if (startNode==null || endNode ==null)return null;
        Set<Node>visited = new HashSet<>();
        Map<Node,Integer>distance = new HashMap<>();
        Map<Node,Node>previous = new HashMap<>();
        Queue<NodeEntry>queue = new PriorityQueue<>(Comparator.comparingInt(ne->ne.priority));
        queue.add(new NodeEntry(startNode,0));
        for (var node:nodes.values())
            distance.put(node,Integer.MAX_VALUE);
        distance.replace(startNode,0);
        while (!queue.isEmpty()){
            var current =queue.remove().node;
            if (visited.contains(current))continue;
            visited.add(current);

            for (var neighbour:current.getEdges()){
                if (visited.contains(neighbour.toNode))continue;

                var newDistance = distance.get(current)+ neighbour.weight;
                if (newDistance <distance.get(neighbour.toNode)){
                    distance.replace(neighbour.toNode,newDistance);
                    queue.add(new NodeEntry(neighbour.toNode,newDistance));
                    previous.put(neighbour.toNode,current);
                }
            }
        }

        return buildPath(endNode, previous);
    }

    private static Path buildPath(Node endNode, Map<Node, Node> previous) {
        Stack<Node>stack = new Stack<>();
        stack.push(endNode);
        var prev= previous.get(endNode);

        while (prev != null){
            stack.push(prev);
            prev= previous.get(prev);
        }

        var path = new Path();
        while (!stack.isEmpty())
            path.addPath(stack.pop().label);
        return path;
    }
  public boolean hasCycle(){
      /**
       * the algo behind the hasCycle is  to start from any node if we have visited that node we pick the next one we do a depthFirstTraversal
       * on that node and pass the current node as parent to its children this will prevent us from going back to the parent and yet we have already
       * visited that parent we do this recursivley until we finished visiting all the children
       * then we visit the neighbour of that node  we check if the visited set contains this neighbour then its true it has cycle
       */
      Set<Node>visited = new HashSet<>();
     for (var node :nodes.values())
         if (!visited.contains(node) &&hasCycle(node,null,visited)) return true;
     return false;
  }
  private boolean hasCycle(Node root,Node parent,Set<Node>visited ){

        visited.add(root);

        for (var neighbour:root.getEdges()){
            if (neighbour.toNode==parent)continue;
            if (visited.contains(neighbour.toNode)|| hasCycle(neighbour.toNode,root,visited))
             return true;
        }
        return false;
    }
    public  WeightedGraph getMinimumSpanningTree(){
        /**
         * algo behind minimuspanning tree is to add all nodes to a tree from the tree we pick any node  and do a depth first traversal
         * from that node then we go the nearest node from the start node then add it to the tree those already discovered node again
         * we pick the next reachable nodes from those existings nodes in the tree at end of visiting all the nodes then our tree is ready
         *
         * priority helps to organize this nodes based on their priority then we construct again this graph as long as we have n-1 edges
         */
        Queue<Edge> edges= new PriorityQueue<>(Comparator.comparingInt(e->e.weight));
         var tree = new WeightedGraph();
         if (nodes.isEmpty()) return tree;
         var startNode =nodes.values().iterator().next();
         if (startNode==null)return null;
         edges.addAll(startNode.getEdges());
         tree.addNode(startNode.label);
        while (tree.nodes.size() <nodes.size()){//n-1 edges
            var minEdge =edges.remove();
            var nextNode = minEdge.toNode;

            if (tree.containsNode(nextNode.label))continue;
            tree.addNode(nextNode.label);
            tree.addEdge(minEdge.fromNode.label,nextNode.label,minEdge.weight);

            for (var neighbour: nextNode.getEdges()){
                if (tree.containsNode(nextNode.label))continue;
                edges.add(neighbour);
            }

        }
        return tree;
    }

    public boolean containsNode(String label){
        return nodes.containsKey(label);
    }

    public void print(){
        for (var node:nodes.values()){
            var target =node.getEdges();

            System.out.println(node +"is connected to "+target);
        }
    }
}
