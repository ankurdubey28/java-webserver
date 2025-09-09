package ThreadPool;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private final ExecutorService threadPool;
    public Server(int poolSize){
        this.threadPool= Executors.newFixedThreadPool(poolSize);
    }

    public void handleClient(Socket clientSocket){
        try (PrintWriter toSocket=new PrintWriter(clientSocket.getOutputStream(),true)){
            toSocket.println("Hello from server"+clientSocket.getInetAddress());
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[]args){
      int port=8000;
      int poolSize=10;
      Server server=new Server(poolSize);

      try{
          ServerSocket serverSocket =new ServerSocket(port);
          System.out.println("Server is listening on port:"+port);

          while (true){
              Socket toClient=serverSocket.accept();
              server.threadPool.execute(()->server.handleClient(toClient));
          }
      }catch (Exception e){
          e.printStackTrace();
      }finally {
          server.threadPool.shutdown();
      }
    }
}
