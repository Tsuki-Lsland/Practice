package upload;

import java.io.*;
import java.net.InetAddress;
import java.net.Socket;

public class Soc {
    static void main(String[] args) throws Exception {
        Socket socket = new Socket(InetAddress.getLocalHost(), 8888);
        String s="d:\\photo\\T.jpg";
        BufferedInputStream br = new BufferedInputStream(new FileInputStream(s));
        OutputStream out = socket.getOutputStream();
        BufferedOutputStream bos = new BufferedOutputStream(out);
        int readLine=0;
        byte []b=new byte[1024];
        while((readLine=br.read(b))!=-1){
            bos.write(b,0,readLine);
        }
        bos.flush();
        br.close();
        socket.shutdownOutput();
        InputStream in = socket.getInputStream();
        BufferedInputStream bin = new BufferedInputStream(in);
        int readLine2=0;
        byte []b2=new byte[1024];
        while((readLine2=bin.read(b2))!=-1){
            System.out.println(new String(b2,0,readLine2));
        }
        socket.shutdownInput();
        in.close();
        bin.close();
        socket.close();
    }
}
