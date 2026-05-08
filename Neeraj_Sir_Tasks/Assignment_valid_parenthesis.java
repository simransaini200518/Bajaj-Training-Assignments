import java.util.*;
class Assignment_valid_parenthesis {
    public boolean isValid(String inStr) {
        // Validates balanced parentheses.
        if(inStr.isEmpty()){
            return true;
        }
        if(inStr.length() == 1){
            return false;
        }
        Stack<Character> charStack = new Stack<>();
        char[] charArr = inStr.toCharArray();
        int ptr = 0;
        while(ptr < charArr.length){
            char currChar = charArr[ptr];
            if(currChar == '('){
                charStack.push(')');
            }
            else if(currChar == '{'){
                charStack.push('}');
            }
           else if(currChar == '['){
                charStack.push(']');
            }
            else{
                if(charStack.isEmpty() || charStack.pop() != currChar){
                    return false;
                }
            }
            ptr++;
        }
        return charStack.isEmpty();
    }
}