public class Hyphen {
    public static String hyphanate(String str){
        char[] strarr = str.toCharArray();
        int i = 0;
        for(int j = 0; j<strarr.length; j++){
            if(strarr[j]=='-'){
                char temp = strarr[i];
                strarr[i] = strarr[j];
                strarr[j] = temp;
                i++;
            }
        }
        return new String(strarr);

    }
    public static void main(String[]args){
        String str = "a-b-c-d-e-f-g";
        String res  = hyphanate(str);
        System.out.println(res);

    }
}
