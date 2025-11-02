package com.hkmx.bio;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Base64;

public class SocketServer {
    public static void main(String[] args) throws IOException {
        System.out.println(Base64.getEncoder().encodeToString("maox".getBytes()));
        ServerSocket serverSocket = new ServerSocket(9000);
        while (true) {
            System.out.println("等待连接。。");

            //阻塞方法
            Socket clientSocket = serverSocket.accept();
            System.out.println("有客户端连接了。。");
            // handler(clientSocket);

            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        handler(clientSocket);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        }
    }

    private static void handler(Socket clientSocket) throws IOException {
        byte[] bytes = new byte[1024];
        System.out.println("准备read。。");
        //接收客户端的数据，阻塞方法，没有数据可读时就阻塞
        int read = clientSocket.getInputStream().read(bytes);
        System.out.println("read完毕。。");
        if (read != -1) {
            System.out.println("接收到客户端的数据：" + new String(bytes, 0, read));
        }
        clientSocket.getOutputStream().write("HelloClient".getBytes());
        clientSocket.getOutputStream().flush();
    }


    public static final int READ_BUFFER_SIZE = 1024;

    /**
     * 读取流中的字符到数组
     * @param in 该方法执行完成不会关闭流
     * @param limit 读取大小限制
     * @return
     * @throws IOException
     */
    public static byte[] readStreamAsByteArray(InputStream in, int limit) throws IOException {
        if (in == null) {
            return new byte[0];
        }

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        byte[] buffer = new byte[READ_BUFFER_SIZE];
        int len = -1;
        int temp = limit - READ_BUFFER_SIZE;
        while ((len = in.read(buffer)) != -1) {
            output.write(buffer, 0, len);
            if(output.size() > temp) {
                if(output.size() == limit) {
                    break;
                }

                byte[] buffer2 = new byte[limit - output.size()];
                while ((len = in.read(buffer2)) != -1) {
                    output.write(buffer2, 0, len);
                    if(output.size() == limit) {
                        break;
                    }
                    buffer2 = new byte[limit - output.size()];
                }

                break;
            }
        }
        return output.toByteArray();
    }
}