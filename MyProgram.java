
public class MyProgram
{
    public static void reverse(String word){
        String reversed = "";
        for(int i=word.length()-1;i>0;i--){
            reversed+=word.charAt(i);
        }
        
        System.out.println(reversed);
    }
    public static void main(String[] args)
    {
        reverse("Apple");
    }
}
