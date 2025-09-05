package NonLinearDataStructures.tries;

import java.util.List;

public class Demo {
    public static void show(){
        var trie = new Trie();
        trie.insert("Morris");
        trie.insert("Mosco");
        var list=List.of("car","care","amo");
        System.out.println(trie.longestCommonPrefix(list.toArray(list.toArray(new String[0]))));

    }
}
