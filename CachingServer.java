import java.util.*;


public class CachingServer {

    public static void p(String str){
        System.out.println(str);
    }

    public static void main(String[] args){

        if (args.length != 2){
            System.out.println("Args required");
            return;
        }

        if (StringStuff.badUrl(args[1])){
            System.out.println("Bad server url");
            return;
        }

        int port = StringStuff.parseInt(args[0]);

        System.out.printf("Caching server started...\nPort: %d\nServer: %s", port, args[1]);
        



        
        



    }
}