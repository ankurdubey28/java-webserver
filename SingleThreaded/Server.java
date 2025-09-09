package SingleThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class Server {
    public void run() throws IOException {
        int port=8010;
        ServerSocket socket=new ServerSocket(port);
//        socket.setSoTimeout(1000);
        Random random=new Random();

        while(true) {
            PrintWriter toClient = null;
            BufferedReader fromClient = null;
            Socket acceptConnection = null;
            try {
                System.out.println("Server is listening on port" + port);
                acceptConnection = socket.accept();
                System.out.println("Connection accepted from client" + acceptConnection.getRemoteSocketAddress());
                toClient = new PrintWriter(acceptConnection.getOutputStream());
                fromClient = new BufferedReader(new InputStreamReader(acceptConnection.getInputStream()));
                toClient.println("Hello from the server"+random.nextInt());
                toClient.close();
                fromClient.close();
                acceptConnection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[]args){
      Server server=new Server();
      try{
          server.run();
      }catch (Exception e){
          e.printStackTrace();
      }
    }

}
