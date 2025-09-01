package LinearDataStructures.stacks;

import java.util.Stack;

public class StringReverser {
    private Stack<String> stack = new Stack<>();

    public void reverse(String sentence){
        if (sentence==null)throw new IllegalArgumentException("Empty Input");
        var words= sentence.split(" ");
        var stringBuilder = new StringBuilder();
        for (var word:words)
            stack.push(word);
        while (!stack.isEmpty())
            stringBuilder.append(stack.pop()).append(" ");
        System.out.println(stringBuilder);
    }
    public void reverseUsingStringBuilder(String sentence){
        var words= sentence.split(" ");
        var stringBuilder = new StringBuilder();
        for (var word:words)
           stringBuilder.append(word);
        var rev=stringBuilder.reverse();
        System.out.println(rev);
    }
}
