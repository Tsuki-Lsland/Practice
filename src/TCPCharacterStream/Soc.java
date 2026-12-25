package TCPCharacterStream;

import java.io.*;
import java.net.InetAddress;
import java.net.Socket;

public class Soc {
    static void main(String[] args) throws Exception {
        Socket socket = new Socket(InetAddress.getLocalHost(), 9998);
        System.out.println("客户端");
        OutputStream out=socket.getOutputStream();
        BufferedWriter b=new BufferedWriter(new OutputStreamWriter(out));
        b.write("你好");
        b.newLine();
        b.flush();
        InputStream in = socket.getInputStream();
        BufferedReader br=new BufferedReader(new InputStreamReader(in));
        String s=br.readLine();
        System.out.println(s);
        socket.close();
        br.close();
        b.close();
    }
}
