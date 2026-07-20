import java.util.*;
import java.io.*;
import java.net.*;

public class CachingServer {

    static HashMap<String, byte[]> cache = new HashMap<>();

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

        try{

            InetAddress address = InetAddress.getByName("localhost");
            ServerSocket serverSocket = new ServerSocket(port, 20, address);

            System.out.printf("Caching server started...\nPort: %d\nServer: %s\n",
                    port, args[1]);

            while(true){

                Socket clientSocket = serverSocket.accept();

                BufferedReader clientIn = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream()));

                OutputStream clientOut = clientSocket.getOutputStream();

                String requestLine = clientIn.readLine();

                if(requestLine == null){
                    clientSocket.close();
                    continue;
                }

                StringTokenizer st = new StringTokenizer(requestLine);

                String method = st.nextToken();
                String path = st.nextToken();

                while(clientIn.readLine().length() != 0);

                if(cache.containsKey(path)){
                    clientOut.write(cache.get(path));
                    clientOut.flush();
                    clientSocket.close();
                    continue;
                }

                URL url = new URL(args[1]);

                Socket server = new Socket(url.getHost(), url.getPort() == -1 ? 80 : url.getPort());

                PrintWriter serverOut = new PrintWriter(server.getOutputStream(), true);

                serverOut.print(method + " " + path + " HTTP/1.1\r\n");
                serverOut.print("Host: " + url.getHost() + "\r\n");
                serverOut.print("Connection: close\r\n");
                serverOut.print("\r\n");
                serverOut.flush();

                InputStream serverIn = server.getInputStream();

                ByteArrayOutputStream response = new ByteArrayOutputStream();

                byte[] buffer = new byte[4096];
                int n;

                while((n = serverIn.read(buffer)) != -1){
                    response.write(buffer, 0, n);
                }

                byte[] data = response.toByteArray();

                cache.put(path, data);

                clientOut.write(data);
                clientOut.flush();

                server.close();
                clientSocket.close();
            }

        } catch(IOException e){
            e.printStackTrace();
        }
    }
}