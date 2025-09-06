package NonLinearDataStructures.graphs;

public class Demo {
    public static void  show(){
        var list = new AdjucencyList();
        list.addNode("C");
        list.addNode("B");
        list.addNode("A");
        list.addNode("D");
        list.addEdge("A","B");
        list.addEdge("B","C");
        list.addEdge("A","C");
        list.addEdge("D","A");
        System.out.println(list.hasCycle());
    }
}
