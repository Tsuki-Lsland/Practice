package TCPByteStream;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;

public class Soc {
    static void main(String[] args) throws Exception {
        Socket socket = new Socket(InetAddress.getLocalHost(), 9998);
        System.out.println("客户端");
        OutputStream out=socket.getOutputStream();
        out.write("你好".getBytes());
        socket.shutdownOutput();
        InputStream in = socket.getInputStream();
        int readLine=0;
        byte[] buffer=new byte[1024];
        while((readLine=in.read(buffer))!=-1) {
            System.out.println(new String(buffer,0,readLine));
        }
        socket.close();
        out.close();
        in.close();
    }
}
