package NonLinearDataStructures.weightedGraph;

public class Demo {
    public static void show(){
        var weighg = new WeightedGraph();
        weighg.addNode("A");
        weighg.addNode("B");
        weighg.addNode("C");
        weighg.addEdge("A","B",1);
        weighg.addEdge("B","C",2);
        weighg.addEdge("A","C",10);
        weighg.getMinimumSpanningTree().print();
    }
}
