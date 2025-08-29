package stacks;

import java.util.Arrays;
import java.util.Stack;

public class BalancedExpression {
    private Stack<Character>stack = new Stack<>();
    private final String leftBrackets ="({[<";
    private final String rightBrackets =")}]>";
    public boolean isBalanced(String expression){
        var chars = expression.toCharArray();

        for (var ch:chars){
             if (isLeftBracket(ch)) {
                 stack.push(ch);
             }
             else if (isRightBracket(ch)) {
                 if (stack.isEmpty())return false;
                 var top = stack.peek();
                 if (bracketMatched(ch, top))
                     stack.pop();
             }
        }
     return stack.isEmpty();
    }

    private boolean bracketMatched(char ch, Character top) {
        return rightBrackets.indexOf(ch) == leftBrackets.indexOf(top);
    }

    private boolean isRightBracket(char ch) {
        return ch == ')' || ch == '}' || ch == ']' || ch == '>';
    }

    private static boolean isLeftBracket(char ch) {
        return ch == '(' || ch == '{' || ch == '[' || ch == '<';
    }
}
