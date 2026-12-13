import java.util.*; 

public class ValidParantheses {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in); 
        String parantheses = sc.nextLine(); 
        if(isValid(parantheses)){
            System.out.println("Valid");
        }else{
            System.out.println("Invalid"); 
        }
    }    
    public static boolean isOpen(char p){
        if(p == '{' || p == '[' || p == '('){
            return true;
        }else{
            return false; 
        }

    }
    public static boolean isMatch(char o, char c){
        if(o == '(' && c == ')'){
            return true; 
        }else if(o == '[' && c == ']'){
            return true; 
        }else if(o == '{' && c == '}'){
            return true; 
        }else{
            return false; 
        }
    }
    public static boolean isValid(String parantheses){
        Stack<Character> st = new Stack<>(); 
        for(char p: parantheses.toCharArray()){
            if(isOpen(p)){
                st.push(p);
            }else{
                if(isMatch(st.peek(),p)){
                    st.pop();
                }
            }
        }
        return st.isEmpty();
    }
}
