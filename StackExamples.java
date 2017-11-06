import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackExamples {
    static boolean validParentheses(String brackets) {
        Deque<Character> expected = new ArrayDeque<>();
        for (int i = 0; i < brackets.length(); i++) {
            char bracket = brackets.charAt(i);
            switch (bracket) {
                case '(': expected.push(')'); break;
                case '[': expected.push(']'); break;
                case '{': expected.push('}'); break;
                default:
                    if (expected.isEmpty() || expected.pop() != bracket) return false;
            }
        }
        return expected.isEmpty();
    }

    static int[] dailyTemperatures(int[] temperatures) {
        int[] waits = new int[temperatures.length];
        Deque<Integer> pending = new ArrayDeque<>();
        for (int today = 0; today < temperatures.length; today++) {
            while (!pending.isEmpty() && temperatures[today] > temperatures[pending.peek()]) {
                int earlierDay = pending.pop();
                waits[earlierDay] = today - earlierDay;
            }
            pending.push(today);
        }
        return waits;
    }

    public static void main(String[] args) {
        System.out.println(validParentheses("{[()]}"));
        System.out.println(validParentheses("([)]"));
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println(Arrays.toString(dailyTemperatures(temperatures)));
    }
}
