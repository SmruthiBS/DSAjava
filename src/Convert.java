public class Convert {
    public static  void main(String[] args){
        String str="HeLLoWorLd";
        upperCaseToLowerCase(str);

    }
    public static void upperCaseToLowerCase(String str){
        char[] ch=str.toCharArray();
        for(int i=0;i<ch.length;i++){
            char c=ch[i];
            if(c>='A'&&c<='Z'){
                {
                    char ans=(char)(c-'A'+'a');
                    ch[i]=ans;

                }

            }

            }
        for(char r:ch){
            System.out.print(r);
        }
    }
}
