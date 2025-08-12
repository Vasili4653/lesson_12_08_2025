public class Main {
    public static void main(String[] args) {

        // char to int  - char - '0'
        //Stack
        Stack<Character> brackets = new Stack<>();
        String s = "([]{)}";// (), {}, []
        for( int i = 0; i < s.length(); i++){
            char b = s.charAt(i);
            if(brackets.isEmpty()){
                brackets.push(b);
                continue;
            }
            char top = brackets.pop();
            if(b == ')' && top == '('){
                continue;
            }
            if(b == ']' && top == '['){
                continue;
            }
            if(b == '}' && top == '{'){
                continue;
            }
            brackets.push(top);
            brackets.push(b);
        }
        System.out.println(brackets.isEmpty());
        System.out.println("***************");
        // Калькулятор
        String m = "2+9-7";
        Stack<Character> calc = new Stack<>();
        for(char c : m.toCharArray()){
            calc.push(c);
            if(calc.size() == 3) {
                int op1 = calc.pop() - '0';
                char operator = calc.pop();
                int op2 = calc.pop() - '0';
                if (operator == '+') {
                    int sum = op1 + op2 + '0';
                    calc.push((char) sum);
                }
                if (operator == '-') {
                    int diff = op2 - op1 + '0';
                    calc.push((char) diff);
                }
            }
        }
        int res = calc.pop() - '0';
        System.out.println(res);
        System.out.println("*********************");
        Stack<Integer> it = new Stack<>();
        it.push(5);
        it.push(-2);
        it.push(1);
        it.push(7);
        for(int c : it){
            System.out.println(c);
        }
    }
}