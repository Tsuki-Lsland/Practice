package upload;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Ser {
    static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(8888);
        System.out.println("正在监听");
        Socket socket = serverSocket.accept();
        InputStream in = socket.getInputStream();
        BufferedInputStream bis = new BufferedInputStream(in);
        int readLine=0;
        byte []b=new byte[1024];
        String s="src\\upload\\S.jpg";
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream(s));
        while((readLine=bis.read(b))!=-1){
            bos.write(b,0,readLine);
        }
        bos.flush();
        bos.close();
        OutputStream os = socket.getOutputStream();
        BufferedOutputStream bos2 = new BufferedOutputStream(os);
        bos2.write("I get.".getBytes());
        bos2.flush();
        socket.shutdownOutput();

        os.close();
        bos2.close();
        bis.close();
        socket.close();
        serverSocket.close();
    }
}
