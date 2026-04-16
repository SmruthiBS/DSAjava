public class VowelReverse {
    public static void main(String[] args){
        String str="youcandoit";
        reverseVowel(str);
    }
   public static void reverseVowel(String str){
        char[] ch=str.toCharArray();
        int i=0;
        int j=ch.length-1;
       while (i<j){
           while(ch[i]!='a'&&ch[i]!='e'&&ch[i]!='i'&&ch[i]!='o'&&ch[i]!='u'){
                i++;
           }
           while(ch[j]!='a'&&ch[j]!='e'&&ch[j]!='i'&&ch[j]!='o'&&ch[j]!='u'){
               j--;
           }
           if(i>=j){
               break;
           }
           char c=ch[i];
           ch[i]=ch[j];
           ch[j]=c;
           i++;
           j--;
       }
       for(char r:ch){
           System.out.print(r);
       }
   }
}
