import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class check {

    public String reverseWords(String str){
        List<String> words=new ArrayList<>();
        StringBuilder word=new StringBuilder();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=' '){
                word.append(str.charAt(i));
            }
            else  if(word.length()>0){
                words.add(word.toString());
                word.setLength(0);
            }
        }

        if(word.length()>0){
            words.add(word.toString());
        }
        Collections.reverse(words);
        return String.join(" ",words);
    }
}
    
public class reversewords {

         public static void main(String[] args) {

            check rw=new check();
            String str="i am Lovish";
            System.out.println(rw.reverseWords(str));
       
    }
    }
   
