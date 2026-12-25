package TCPByteStream;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Ser {
    static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(9998);
        System.out.println("正在监听");
        Socket socket = serverSocket.accept();//没连接到的话会阻塞在这边
        System.out.println(socket.getClass());
        InputStream in = socket.getInputStream();//没读取到的话也会阻塞在这边
        int readLine=0;
        byte [] buffer=new byte[1024];
        while((readLine=in.read(buffer))!=-1) {
            System.out.println(new String(buffer,0,readLine));
        }
        OutputStream out = socket.getOutputStream();
        out.write("我好".getBytes());
        socket.shutdownOutput();
        in.close();
        socket.close();
        serverSocket.close();
        out.close();
    }
}
