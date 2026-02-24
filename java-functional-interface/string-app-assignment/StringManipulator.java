package StringApp;

public class StringManipulator {
    String convert(String str, StringOperation so){
        return so.operate(str);
    }
}
