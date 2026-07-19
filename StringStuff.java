import java.util.*;



public class StringStuff {

    public static HashMap<Integer,Integer> numericAsciiMap(){
        HashMap<Integer, Integer> map = new HashMap<>();

        int i = 0;
        int j = 48;

        while( i < 10){
            map.put(j++, i++);
        }

        return map;
    }

    public static boolean isNumeric(String str){
        
        if ((str == null) || (str.length() == 0)) return false;

        for (int i = 0; i < str.length(); i++){

            char c = str.charAt(i);

            if ((c < '0') || (c > '9')) return false;
        }

        return true;
    }


    public static int parseInt(String str){
        
        if (str.length() > 4) return -1;
        if (!isNumeric(str)) return -1;

        HashMap<Integer, Integer> map = numericAsciiMap();

        int parsed = 0;
        int i = 0;
        int length = str.length();

        while(i < str.length()){

            int c = str.charAt(i);

            int digit = map.get(c);

            if (length == 4){
                parsed += digit * 1000;
            } 
            else if (length == 3){
                parsed += digit * 100;
            }
            else if (length == 2){
                parsed += digit * 10;
            }
            else if (length == 1){
                parsed += digit;
            }

            length--;
            i++;
        }

        return parsed;
    }


    public static boolean badUrl(String str){

        if (!str.startsWith("https://")) return true;

        if (!(str.endsWith(".com")) && !(str.endsWith(".org")) &&
        !(str.endsWith(".io")) && !(str.endsWith(".edu")) &&
        !(str.endsWith(".penis"))) {
            return true;
        }

        return false;
    }
}