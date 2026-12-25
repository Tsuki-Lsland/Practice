package TCPCharacterStream;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Ser {
    static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(9998);
        System.out.println("正在监听");
        Socket socket = serverSocket.accept();//没连接到的话会阻塞在这边
        System.out.println(socket.getClass());
        InputStream in = socket.getInputStream();//没读取到的话也会阻塞在这边
        BufferedReader br=new BufferedReader(new InputStreamReader(in));
        String s=br.readLine();
        System.out.println(s);
        OutputStream out = socket.getOutputStream();
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(out));
        bw.write("我很好");
        bw.newLine();
        bw.flush();
        br.close();
        bw.close();
        serverSocket.close();
        socket.close();
    }
}
