package NonLinearDataStructures.weightedGraph;

import java.util.ArrayList;
import java.util.List;

public class Path {
    private List<String>paths= new ArrayList<>();
    public void addPath(String path){
        paths.add(path);
    }

    @Override
    public String toString() {
        return ""+paths;
    }
}
